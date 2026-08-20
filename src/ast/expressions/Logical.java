package ast.expressions;

import visitor.Visitor;

public class Logical extends AbstractExpression {

    private String operator;

    private Expression left, right;

    public Logical(int line, int column, String operator, Expression left, Expression right) {
        super(line,column);

        this.operator = operator;
        this.left = left;
        this.right = right;
    }


    public Expression getLeft() {
        return left;
    }

    public Expression getRight() {
        return right;
    }

    public String getOperator() {
        return operator;
    }

    public void setLeft(Expression left) {
        this.left = left;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public void setRight(Expression right) {
        this.right = right;
    }

    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }
}
