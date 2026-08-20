package ast.expressions;

import ast.AbstractLocatable;
import ast.types.Type;

public abstract class AbstractExpression extends AbstractLocatable implements Expression{


    private boolean lValue;
    private Type type;


    public AbstractExpression(int line, int column){
        super(line, column);
    }


    @Override
    public void setLValue(boolean lValue) {
        this.lValue = lValue;
    }

    @Override
    public boolean getLValue() {
        return lValue;
    }

    @Override
    public void setType(Type type) {
        this.type = type;
    }

    @Override
    public Type getType() {
        return type;
    }
}
