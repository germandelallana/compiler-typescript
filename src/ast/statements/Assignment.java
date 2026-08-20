package ast.statements;

import ast.AbstractLocatable;
import ast.expressions.Expression;
import visitor.Visitor;

public class Assignment extends AbstractStatement{

    private Expression left, right;


    public Assignment(int line, int column, Expression left, Expression right){
        super(line, column);
        this.left =left;
        this.right=right;
    }

    public void setRight(Expression right) {
        this.right = right;
    }

    public void setLeft(Expression left) {
        this.left = left;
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
