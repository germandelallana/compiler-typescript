package ast.expressions;

import visitor.Visitor;

public class FieldAccess extends AbstractExpression{

    private Expression expression;
    private String name;

    public FieldAccess(int line, int column, Expression expression, String name){
        super(line,column);
        this.name = name;
        this.expression=expression;
    }

    public Expression getExpression() {
        return expression;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }
}
