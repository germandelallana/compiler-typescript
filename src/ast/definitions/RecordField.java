package ast.definitions;

import ast.AbstractLocatable;
import ast.types.Type;
import visitor.Visitor;

public class RecordField extends AbstractDefinition{

    int offset;

    public RecordField(int line, int column, String name, Type type) {
        super(line, column,type,name);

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
        return "[Field[name:"+getName()+",type:"+getType().toString() +" offset:"+offset+"]";
    }
}
