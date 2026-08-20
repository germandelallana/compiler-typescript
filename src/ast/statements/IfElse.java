package ast.statements;

import ast.AbstractLocatable;
import ast.expressions.Expression;
import visitor.Visitor;

import java.util.ArrayList;
import java.util.List;

public class IfElse extends  AbstractStatement {

    private Expression condition;
    private List<Statement> ifBody = new ArrayList<>();
    private List<Statement> elseBody = new ArrayList<>();

    public IfElse(int line, int column, Expression condition, List<Statement> ifBody, List<Statement> elseBody) {
        super(line, column);

        this.condition = condition;
        this.ifBody = ifBody;
        this.elseBody = elseBody;
    }

    public Expression getCondition() {
        return condition;
    }

    public List<Statement> getIfBody() {
        return ifBody;
    }

    public List<Statement> getElseBody() {
        return elseBody;
    }

    public void setIfBody(List<Statement> body) {
        this.ifBody = body;
    }
    public void setElseBody(List<Statement> body) {
        this.elseBody = body;
    }

    public void setCondition(Expression condition) {
        this.condition = condition;
    }


    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }
}
