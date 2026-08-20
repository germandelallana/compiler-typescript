package semantic;

import ast.definitions.FunctionDefinition;
import ast.expressions.*;
import ast.statements.*;
import ast.types.*;
import visitor.AbstractVisitor;

import java.util.List;

public class TypeCheckingVisitor extends AbstractVisitor<Type, Void> {

    @Override
    public Void visit(FunctionDefinition functionDefinition, Type type) {
      functionDefinition.getType().accept(this, type);

        for (Statement statement : functionDefinition.getStatements()) {
            statement.accept(this, ((FunctionType) functionDefinition.getType()).getReturnType());
        }
        return null;
    }

    @Override
    public Void visit(Return r, Type type) {
        super.visit(r, type);
        r.getParam().getType().mustPromotesTo(type, r);
        return null;
    }

    @Override
    public Void visit(Assignment assignment, Type param) {
        super.visit(assignment, param);
        assignment.getRight().getType().mustPromotesTo(assignment.getLeft().getType(), assignment);

        return null;
    }

    @Override
    public Void visit(Invocation invocation, Type param){
        super.visit(invocation, param);
        List<Type> types = invocation.getArguments().stream().map(argument -> argument.getType()).toList();
        invocation.setType(invocation.getName().getType().parenthesis(types, invocation));
        return  null;
    }

    @Override
    public Void visit(IntLiteral intLiteral, Type param) {

        super.visit(intLiteral, param);
        intLiteral.setType(IntType.getInstance());
        return null;
    }

    @Override
    public Void visit(NumberLiteral numberLiteral, Type param) {

        super.visit(numberLiteral, param);
        numberLiteral.setType(NumberType.getInstance());
        return null;
    }

    @Override
    public Void visit(CharLiteral charLiteral, Type param) {

        super.visit(charLiteral, param);
        charLiteral.setType(CharType.getInstance());
        return null;
    }

    @Override
    public Void visit(Variable variable, Type param) {

        super.visit(variable, param);
        variable.setType(variable.getDefinition().getType());
        return null;
    }



    @Override
    public Void visit(Input input, Type param) {

        super.visit(input, param);
        input.getParam().getType().mustBeBuiltIn(input);
        return null;
    }

    @Override
    public Void visit(Log log, Type param) {

        super.visit(log, param);
        log.getParam().getType().mustBeBuiltIn(log);
        return null;
    }

    @Override
    public Void visit(IfElse ifElse, Type param) {

        super.visit(ifElse, param);
        ifElse.getCondition().getType().mustBeLogical(ifElse);
        return null;
    }

    @Override
    public Void visit(Comparative comparative, Type type){
        super.visit(comparative, type);
        comparative.setType(comparative.getLeft().getType().comparison(comparative.getRight().getType(), comparative));
        return null;
    }

    @Override
    public Void visit(ArrayAccess arrayAccess, Type type){
        super.visit(arrayAccess, type);
        arrayAccess.setType(arrayAccess.getLeft().getType().squareBrackets(arrayAccess.getRight().getType(), arrayAccess));
        return null;
    }
    @Override
    public Void visit(UnaryNot unaryNot, Type type){
        super.visit(unaryNot, type);
        unaryNot.setType(unaryNot.getOperand().getType().logical(unaryNot));
        return null;
    }



    @Override
    public Void visit(UnaryMinus unaryMinus, Type type){
        super.visit(unaryMinus, type);
        unaryMinus.setType(unaryMinus.getOperand().getType().arithmetic(unaryMinus));
        return null;
    }

    @Override
    public Void visit(Arithmetic arithmetic, Type type) {
        super.visit(arithmetic, type);
        arithmetic.setType(arithmetic.getLeft().getType().arithmetic(arithmetic.getRight().getType(),arithmetic));
        return null;
    }

    @Override
    public Void visit(Logical logical, Type type){
        super.visit(logical, type);
        logical.setType(logical.getLeft().getType().logical(logical.getRight().getType(), logical));
        return null;
    }


    @Override
    public Void visit(While w, Type param) {
        super.visit(w, param);
        w.getCondition().getType().mustBeLogical(w);
        return null;
    }

    @Override
    public Void visit(Cast cast, Type param){
        super.visit(cast, param);
        cast.setType(cast.getExpression().getType().cast(cast.getType(), cast));
        return null;
    }

    @Override
    public Void visit(FieldAccess fieldAccess, Type param) {

        super.visit(fieldAccess, param);
        fieldAccess.setType(fieldAccess.getExpression().getType().dot(fieldAccess.getName(), fieldAccess));
        return null;
    }
}
