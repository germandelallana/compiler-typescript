package visitor;

import ast.Program;
import ast.definitions.FunctionDefinition;
import ast.definitions.RecordField;
import ast.definitions.VariableDefinition;
import ast.expressions.*;
import ast.statements.*;
import ast.types.*;
import ast.types.ErrorType;

public abstract class AbstractVisitor<PT, RT> implements Visitor<PT, RT>{


    @Override
    public RT visit(Variable variable, PT param) {
        return null;
    }

    @Override
    public RT visit(Program program, PT param) {
        program.getDefinitions().forEach(definition -> definition.accept(this,param));
        return null;
    }

    @Override
    public RT visit(Arithmetic arithmetic, PT param) {
        arithmetic.getLeft().accept(this, param);
        arithmetic.getRight().accept(this,param);
        return null;
    }

    @Override
    public RT visit(ArrayAccess arrayAccess, PT param) {
        arrayAccess.getLeft().accept(this, param);
        arrayAccess.getRight().accept(this,param);
        return null;
    }

    @Override
    public RT visit(Cast cast, PT param) {
        cast.getExpression().accept(this, param);
        cast.getType().accept(this, param);
        return null;
    }

    @Override
    public RT visit(CharLiteral charLiteral, PT param) {
        return null;
    }

    @Override
    public RT visit(Comparative comparative, PT param) {
        comparative.getLeft().accept(this, param);
        comparative.getRight().accept(this,param);
        return null;
    }

    @Override
    public RT visit(FieldAccess fieldAccess, PT param) {
        fieldAccess.getExpression().accept(this, param);
        return null;
    }

    @Override
    public RT visit(IntLiteral intLiteral, PT param) {
        return null;
    }

    @Override
    public RT visit(Logical logical, PT param) {
        logical.getLeft().accept(this, param);
        logical.getRight().accept(this,param);
        return null;
    }

    @Override
    public RT visit(NumberLiteral numberLiteral, PT param) {
        return null;
    }

    @Override
    public RT visit(UnaryMinus unaryMinus, PT param) {
        unaryMinus.getOperand().accept(this, param);
        return null;
    }

    @Override
    public RT visit(UnaryNot unaryNot, PT param) {
        unaryNot.getOperand().accept(this,param);
        return null;
    }

    @Override
    public RT visit(IfElse ifElse, PT param) {
        ifElse.getCondition().accept(this, param);
        ifElse.getIfBody().forEach(statement -> statement.accept(this, param));
        ifElse.getElseBody().forEach(statement -> statement.accept(this, param));

        return null;
    }

    @Override
    public RT visit(Assignment assignment, PT param) {
        assignment.getLeft().accept(this, param);
        assignment.getRight().accept(this, param);
        return null;
    }

    @Override
    public RT visit(Input input, PT param) {
        input.getParam().accept(this, param);
        return null;
    }

    @Override
    public RT visit(Invocation invocation, PT param) {
        invocation.getName().accept(this, param);
        invocation.getArguments().forEach( arg -> arg.accept(this,param));
        return null;
    }

    @Override
    public RT visit(Log log, PT param) {
        log.getParam().accept(this, param);
        return null;
    }

    @Override
    public RT visit(Return aReturn, PT param) {
        aReturn.getParam().accept(this, param);
        return null;
    }

    @Override
    public RT visit(While aWhile, PT param) {
        aWhile.getCondition().accept(this, param);
        aWhile.getBody().forEach(statement -> statement.accept(this, param));
        return null;
    }

    @Override
    public RT visit(FunctionDefinition functionDefinition, PT param) {
        functionDefinition.getType().accept(this, param);
        functionDefinition.getStatements().forEach(statement -> statement.accept(this,param));
        return null;
    }

    @Override
    public RT visit(RecordField recordField, PT param) {
        recordField.getType().accept(this, param);
        return null;
    }

    @Override
    public RT visit(VariableDefinition variableDefinition, PT param) {
        variableDefinition.getType().accept(this, param);
        return null;
    }

    @Override
    public RT visit(ArrayType arrayType, PT param) {
        arrayType.getElementType().accept(this, param);
        return null;
    }

    @Override
    public RT visit(CharType charType, PT param) {
        return null;
    }

    @Override
    public RT visit(FunctionType functionType, PT param) {
        functionType.getReturnType().accept(this, param);
        functionType.getParams().forEach(variableDefinition -> variableDefinition.accept(this, param));

        return null;
    }

    @Override
    public RT visit(IntType intType, PT param) {
        return null;
    }

    @Override
    public RT visit(NumberType numberType, PT param) {
        return null;
    }

    @Override
    public RT visit(RecordType recordType, PT param) {
        recordType.getFields().forEach(recordField -> recordField.accept(this, param));
        return null;
    }



    @Override
    public RT visit(VoidType voidType, PT param) {
        return null;
    }

    @Override
    public RT visit(ErrorType errorType, PT param) {
        return null;
    }
}
