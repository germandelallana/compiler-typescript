package ast.definitions;

import ast.AbstractLocatable;
import ast.types.Type;

public abstract class AbstractDefinition extends AbstractLocatable implements Definition{

    private int scope;

    private Type type;
    private String name;

    public AbstractDefinition(int line, int column,Type type, String name) {
        super(line, column);
        this.name = name;
        this.type=type;
    }


    @Override
    public String getName(){
        return name;
    }

    @Override
    public Type getType(){
        return type;
    }

    @Override
    public int getScope() {
        return scope;
    }

    @Override
    public void setScope(int scope) {
        this.scope = scope;
    }
}
