package ast.expressions;

import visitor.Visitor;

public class Comparative extends AbstractExpression {

    private Expression left, right;

    private String operator;


    public Comparative(int line, int column, String operator, Expression left, Expression right) {
        super(line,column);

        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    public void setRight(Expression right) {
        this.right = right;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public void setLeft(Expression left) {
        this.left = left;
    }

    public String getOperator() {
        return operator;
    }

    public Expression getRight() {
        return right;
    }

    public Expression getLeft() {
        return left;
    }

    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }
}
