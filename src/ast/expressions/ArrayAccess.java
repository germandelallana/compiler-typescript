package ast.expressions;

import visitor.Visitor;

public class ArrayAccess extends AbstractExpression {

    Expression left, right;

    public ArrayAccess(int line, int column, Expression left, Expression right) {
        super(line,column);
        this.left = left;
        this.right = right;
    }

    public Expression getLeft() {
        return left;
    }

    public Expression getRight() {
        return right;
    }

    public void setLeft(Expression left) {
        this.left = left;
    }

    public void setRight(Expression right) {
        this.right = right;
    }


    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this,param);
    }
}
