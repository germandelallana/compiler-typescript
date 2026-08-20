package codegen;

import ast.Program;
import ast.definitions.Definition;
import ast.definitions.FunctionDefinition;
import ast.definitions.VariableDefinition;
import ast.statements.*;
import ast.types.FunctionType;
import ast.types.IntType;
import ast.types.VoidType;

public class ExecuteCGVisitor extends AbstractCGVisitor<FunctionDefinition, Void>{

    private  ValueCGVisitor valueCGVisitor;
    private  AddressCGVisitor addressCGVisitor;

    public ExecuteCGVisitor(CodeGenerator codeGenerator) {
        setCodeGenerator(codeGenerator);
        this.valueCGVisitor = new ValueCGVisitor(codeGenerator);
        this.addressCGVisitor = new AddressCGVisitor(codeGenerator);
        this.valueCGVisitor.setAddressCGVisitor(addressCGVisitor);
        this.addressCGVisitor.setValueCGVisitor(valueCGVisitor);
    }


    @Override
    public Void visit(Program program, FunctionDefinition param){

        for(Definition definition: program.getDefinitions()){
            if(definition instanceof VariableDefinition){
                definition.accept(this, param);
            }
        }
         getCodeGenerator().mainInvocation();

        for(Definition definition: program.getDefinitions()){
            if(definition instanceof FunctionDefinition){
                getCodeGenerator().line(definition.getLine());
                definition.accept(this, param);
            }
        }

        return null;
    }

    @Override
    public Void visit(Assignment assignment, FunctionDefinition param){
        getCodeGenerator().line(assignment.getLine());
        getCodeGenerator().comment(" * Assignment");
        assignment.getLeft().accept(this.addressCGVisitor,param);
        assignment.getRight().accept(this.valueCGVisitor,param);
        getCodeGenerator().convertTo(assignment.getRight().getType(), assignment.getLeft().getType());
        getCodeGenerator().store(assignment.getLeft().getType());

        return null;
    }

    @Override
    public Void visit(FunctionType functionType, FunctionDefinition param){
        functionType.getParams().forEach(variableDefinition -> variableDefinition.accept(this,param));
        return null;
    }
    @Override
    public Void visit(Input input, FunctionDefinition param) {
        getCodeGenerator().line(input.getLine());
        getCodeGenerator().comment(" * Read");
        input.getParam().accept(addressCGVisitor,param);
        getCodeGenerator().in(input.getParam().getType());
        getCodeGenerator().store(input.getParam().getType());
        return null;
    }

    @Override
    public Void visit(Log log, FunctionDefinition param) {
        getCodeGenerator().line(log.getLine());
        getCodeGenerator().comment(" * Write");
        log.getParam().accept(valueCGVisitor,param);
        getCodeGenerator().out(log.getParam().getType());
        return null;
    }


    @Override
    public Void visit(While w, FunctionDefinition param){

        String cond = getCodeGenerator().nextLabel();
        String end = getCodeGenerator().nextLabel();
        getCodeGenerator().line(w.getLine());
        getCodeGenerator().comment(" * While");

        getCodeGenerator().line(w.getLine());
        getCodeGenerator().label(cond);
        w.getCondition().accept(valueCGVisitor, param);
        getCodeGenerator().convertTo(w.getCondition().getType(), IntType.getInstance());

        getCodeGenerator().jz(end);
        getCodeGenerator().comment(" * While body");
        w.getBody().forEach(stm -> stm.accept(this, param));
        getCodeGenerator().jmp(cond);
        getCodeGenerator().label(end);
        return null;
    }

    @Override
    public Void visit(IfElse ifElse, FunctionDefinition param){
        String elseCond = getCodeGenerator().nextLabel();
        String end = getCodeGenerator().nextLabel();
        getCodeGenerator().line(ifElse.getLine());
        getCodeGenerator().comment(" * If");

        getCodeGenerator().line(ifElse.getLine());
        ifElse.getCondition().accept(valueCGVisitor, param);
        getCodeGenerator().convertTo(ifElse.getCondition().getType(), IntType.getInstance());
        getCodeGenerator().jz(elseCond);
        getCodeGenerator().comment(" * if body");
        ifElse.getIfBody().forEach(stm -> stm.accept(this, param));
        getCodeGenerator().jmp(end);
        getCodeGenerator().label(elseCond);
        getCodeGenerator().comment(" * else body");
        ifElse.getElseBody().forEach(stm -> stm.accept(this, param));
        getCodeGenerator().label(end);
        return null;
    }

    @Override
    public Void visit(VariableDefinition variableDefinition, FunctionDefinition param){
        getCodeGenerator().comment(" * "+variableDefinition.getType().toString()+" " + variableDefinition.getName() + " (offset "+variableDefinition.getOffset()+")");

        return null;
    }


    @Override
    public Void visit(FunctionDefinition functionDefinition, FunctionDefinition param){
        getCodeGenerator().function(functionDefinition.getName());
        getCodeGenerator().comment(" * Parameters");
//        for(VariableDefinition variableDefinition: ((FunctionType)functionDefinition.getType()).getParams()){
//            variableDefinition.accept(this, param);
//        }
        functionDefinition.getType().accept(this, param); //deberia ser igual que lo anterior
        getCodeGenerator().comment(" * Local variables");

        getCodeGenerator().enter(functionDefinition.bytesLocalSum());

        int bytesParams = ((FunctionType)functionDefinition.getType()).getParams().stream().mapToInt(
                p -> p.getType().numberOfBytes()).sum();
        for(Statement stm: functionDefinition.getStatements()){
            stm.accept(this, functionDefinition); //pasar la definicion de funcion a los hijos
        }

        if(((FunctionType)functionDefinition.getType()).getReturnType().equals(VoidType.getInstance())) { // si no tiene return 0 byte
            getCodeGenerator().ret(0, functionDefinition.bytesLocalSum(),bytesParams);
        }
        return null;
    }

    @Override
    public Void visit(Return r,FunctionDefinition param){
        getCodeGenerator().line(r.getLine());
        getCodeGenerator().comment(" * Return");
        r.getParam().accept(valueCGVisitor,param);
        getCodeGenerator().convertTo(r.getParam().getType(), ((FunctionType) param.getType()).getReturnType());
        getCodeGenerator().ret(((FunctionType) param.getType()).getReturnType().numberOfBytes(), param.bytesLocalSum(),
                ((FunctionType) param.getType()).getParams().stream().mapToInt(p-> p.getType().numberOfBytes()).sum());
        return null;
    }

    @Override
    public Void visit(Invocation invocation, FunctionDefinition param){
        getCodeGenerator().line(invocation.getLine());

        invocation.accept(valueCGVisitor, param);

        if(!(((FunctionType) invocation.getName().getType()).getReturnType() == VoidType.getInstance()))
            getCodeGenerator().pop(((FunctionType) invocation.getName().getType()).getReturnType());
        return null;
    }
}
