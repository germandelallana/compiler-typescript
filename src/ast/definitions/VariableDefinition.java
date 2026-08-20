package ast.definitions;

import ast.statements.Statement;
import ast.types.Type;
import visitor.Visitor;

public class VariableDefinition extends AbstractDefinition implements Statement {


    private int offset;

    public VariableDefinition(int line, int column, Type type, String name) {
        super(line, column, type, name);

    }

    public VariableDefinition(int line, int column, String name, Type type) {
        super(line, column, type, name);

    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public int getOffset() {
        return offset;
    }




    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }


    @Override
    public String toString(){
        return getName() + ":" + getType();
    }
}
