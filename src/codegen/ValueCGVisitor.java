package codegen;

import ast.definitions.FunctionDefinition;
import ast.expressions.*;
import ast.statements.Invocation;
import ast.types.FunctionType;
import ast.types.IntType;
import ast.types.RecordType;
import ast.types.Type;

public class ValueCGVisitor extends AbstractCGVisitor<FunctionDefinition,Void>{

    private  AddressCGVisitor addressCGVisitor;
    public ValueCGVisitor(CodeGenerator codeGenerator) {
        setCodeGenerator(codeGenerator);
    }

    public void setAddressCGVisitor(AddressCGVisitor addressCGVisitor){
        this.addressCGVisitor = addressCGVisitor;
    }


    @Override
    public Void visit(CharLiteral charLiteral, FunctionDefinition param) {
        getCodeGenerator().pushb(charLiteral.getValue());
        return null;
    }


    @Override
    public Void visit(IntLiteral intLiteral, FunctionDefinition param) {
        getCodeGenerator().pushi(intLiteral.getValue());
        return null;
    }

    @Override
    public Void visit(NumberLiteral numberLiteral, FunctionDefinition param) {
        getCodeGenerator().pushf(numberLiteral.getValue());
        return null;
    }

    @Override
    public Void visit(Variable variable, FunctionDefinition param) {
        variable.accept(addressCGVisitor, param);
        getCodeGenerator().load(variable.getType());
        return null;
    }

    @Override
    public Void visit(Arithmetic arithmetic, FunctionDefinition param) {
        arithmetic.getLeft().accept(this, param);
        getCodeGenerator().convertTo(arithmetic.getLeft().getType(), arithmetic.getType());
        arithmetic.getRight().accept(this, param);
        getCodeGenerator().convertTo(arithmetic.getRight().getType(), arithmetic.getType());
        getCodeGenerator().arithmetic(arithmetic.getOperator(), arithmetic.getType());
        return null;
    }

    @Override
    public Void visit(FieldAccess fieldAccess, FunctionDefinition param){
        fieldAccess.accept(addressCGVisitor, param);
        getCodeGenerator().load(fieldAccess.getType());
        return null;
    }

    @Override
    public Void visit(ArrayAccess arrayAccess, FunctionDefinition param){
        arrayAccess.accept(addressCGVisitor, param);
        getCodeGenerator().load(arrayAccess.getType());
        return null;
    }

    @Override
    public Void visit(Comparative comparative, FunctionDefinition param) {
        // 1 calculamos cual es el tipo mayor antes de meter nada a la pila
        Type typeBigger = comparative.getLeft().getType().bigger(comparative.getRight().getType(), comparative);

        comparative.getLeft().accept(this, param);

        // si el tipo izquierdo es el menor lo promocionamos
        if (typeBigger.equals(comparative.getRight().getType())) {
            getCodeGenerator().convertTo(comparative.getLeft().getType(), comparative.getRight().getType());
        }

        comparative.getRight().accept(this, param);

        // si el tipo derecho es el menor lo promocionamos
        if (typeBigger.equals(comparative.getLeft().getType())) {
            getCodeGenerator().convertTo(comparative.getRight().getType(), comparative.getLeft().getType());
        }

        // ahora que ambos elementos son del tipo mayor comparamos
        getCodeGenerator().comparative(comparative.getOperator(), typeBigger);

        return null;
    }


    @Override
    public Void visit(Logical logical, FunctionDefinition param) {
        logical.getLeft().accept(this, param);
        logical.getRight().accept(this, param);

        //convertir a entero siempre
        getCodeGenerator().convertTo(logical.getLeft().getType(), IntType.getInstance());
        getCodeGenerator().convertTo(logical.getRight().getType(), IntType.getInstance());
        getCodeGenerator().logical(logical.getOperator());
        return null;
    }

    @Override
    public Void visit(UnaryNot unaryNot, FunctionDefinition param) {
        unaryNot.getOperand().accept(this, param);
        getCodeGenerator().convertTo(unaryNot.getOperand().getType(), IntType.getInstance());
        getCodeGenerator().not();
        return null;
    }
    @Override
    public Void visit(UnaryMinus unaryMinus, FunctionDefinition param) {
        getCodeGenerator().pushi(0);
        getCodeGenerator().convertTo(IntType.getInstance(), unaryMinus.getType());
        unaryMinus.getOperand().accept(this, param);
        getCodeGenerator().convertTo(unaryMinus.getOperand().getType(), unaryMinus.getType());
        getCodeGenerator().sub(unaryMinus.getType());
        return null;
    }


    @Override
    public Void visit(Invocation invocation, FunctionDefinition param){
        for(int i=0; i < invocation.getArguments().size(); i++){
            invocation.getArguments().get(i).accept(this, param);
            getCodeGenerator().convertTo(invocation.getArguments().get(i).getType(),
                    ((FunctionType) invocation.getName().getType()).getParams().get(i).getType());
        }
        getCodeGenerator().call(invocation.getName().getName());
        return null;
    }

    @Override
    public Void visit(Cast cast, FunctionDefinition param) {
        cast.getExpression().accept(this, param);
        getCodeGenerator().convertTo(cast.getExpression().getType(), cast.getType());
        return null;
    }


}
