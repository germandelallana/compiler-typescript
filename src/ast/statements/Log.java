package ast.statements;

import ast.AbstractLocatable;
import ast.expressions.Expression;
import visitor.Visitor;

public class Log extends  AbstractStatement{

    private Expression param;

    public Log(int line, int column, Expression expression) {
        super(line, column);

        this.param = expression;
    }

    public Expression getParam() {
        return param;
    }

    public void setParam(Expression param) {
        this.param = param;
    }

    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }
}
