package ast.types;

import visitor.Visitor;

public class VoidType extends AbstractType{


    private static VoidType instance = new VoidType();

    public static VoidType getInstance() {
        return instance;
    }

    private VoidType(){}

    @Override
    public String toString(){
        return "VoidType";
    }

    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }

}
