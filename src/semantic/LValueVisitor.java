package semantic;

import ast.expressions.*;
import ast.statements.*;
import ast.types.ErrorType;
import visitor.AbstractVisitor;

public class LValueVisitor extends AbstractVisitor<Void, Void> {


    @Override
    public Void visit(Assignment assignment, Void param) {

        super.visit(assignment, param);
        if(!assignment.getLeft().getLValue())
            new ErrorType("La parte izquierda de la asignacion debe ser un LValue", assignment);
        return null;
    }

    @Override
    public Void visit(Input input, Void param) {
        super.visit(input, param);
        if(!input.getParam().getLValue())
            new ErrorType("El parametro del input debe ser un LValue", input);
        return null;
    }

    @Override
    public Void visit(Variable variable, Void param) {
       super.visit(variable, param);
       variable.setLValue(true);
       return null;
    }


    @Override
    public Void visit(Arithmetic arithmetic, Void param) {
        super.visit(arithmetic, param);
        arithmetic.setLValue(false);
        return null;
    }

    @Override
    public Void visit(ArrayAccess arrayAccess, Void param) {
        super.visit(arrayAccess, param);
        arrayAccess.setLValue(true);
        return null;
    }

    @Override
    public Void visit(Cast cast, Void param) {
        super.visit(cast, param);
        cast.setLValue(false);
        return null;
    }

    @Override
    public Void visit(CharLiteral charLiteral, Void param) {
        super.visit(charLiteral, param);
        charLiteral.setLValue(false);
        return null;
    }

    @Override
    public Void visit(Comparative comparative, Void param) {
        super.visit(comparative, param);
        comparative.setLValue(false);
        return null;
    }

    @Override
    public Void visit(FieldAccess fieldAccess, Void param) {
        super.visit(fieldAccess, param);
        fieldAccess.setLValue(true);
        return null;
    }

    @Override
    public Void visit(IntLiteral intLiteral, Void param) {
        super.visit(intLiteral, param);
        intLiteral.setLValue(false);
        return null;
    }

    @Override
    public Void visit(Logical logical, Void param) {
        super.visit(logical, param);
        logical.setLValue(false);
        return null;
    }

    @Override
    public Void visit(NumberLiteral numberLiteral, Void param) {
        super.visit(numberLiteral, param);
        numberLiteral.setLValue(false);
        return null;
    }

    @Override
    public Void visit(UnaryMinus unaryMinus, Void param) {
        super.visit(unaryMinus, param);
        unaryMinus.setLValue(false);
        return null;
    }

    @Override
    public Void visit(UnaryNot unaryNot, Void param) {
        super.visit(unaryNot, param);
        unaryNot.setLValue(false);
        return null;
    }

    @Override
    public Void visit(Invocation invocation, Void param) {
        super.visit(invocation, param);
        invocation.setLValue(false);
        return null;
     }

}
