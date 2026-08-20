package codegen;

import ast.definitions.FunctionDefinition;
import ast.definitions.VariableDefinition;
import ast.expressions.ArrayAccess;
import ast.expressions.FieldAccess;
import ast.expressions.Variable;
import ast.types.IntType;
import ast.types.RecordType;

public class AddressCGVisitor extends AbstractCGVisitor<FunctionDefinition,Void>{

    private ValueCGVisitor valueCGVisitor;
    public AddressCGVisitor(CodeGenerator codeGenerator) {
        setCodeGenerator(codeGenerator);

    }

    public void setValueCGVisitor(ValueCGVisitor valueCGVisitor){
        this.valueCGVisitor = valueCGVisitor;
    }


    @Override
    public Void visit(Variable variable, FunctionDefinition param) {
        if(variable.getDefinition().getScope() == 0){
            getCodeGenerator().pusha(((VariableDefinition) variable.getDefinition()).getOffset());
        }else{
            getCodeGenerator().pushBP();
            getCodeGenerator().pushi(((VariableDefinition) variable.getDefinition()).getOffset());
            getCodeGenerator().addi();
        }

        return null;
    }

    @Override
    public Void visit(FieldAccess fieldAccess, FunctionDefinition param){
        fieldAccess.getExpression().accept(this, param);
        getCodeGenerator().pushi(((RecordType) fieldAccess.getExpression().getType()).getField(fieldAccess.getName()).getOffset());
        getCodeGenerator().addi();
        return null;
    }

    @Override
    public Void visit(ArrayAccess arrayAccess, FunctionDefinition param){
        arrayAccess.getLeft().accept(this, param);
        arrayAccess.getRight().accept(valueCGVisitor,param);
        getCodeGenerator().convertTo(arrayAccess.getRight().getType(), IntType.getInstance());
        getCodeGenerator().pushi(arrayAccess.getType().numberOfBytes());
        getCodeGenerator().muli();
        getCodeGenerator().addi();
        return null;
    }
}
