package ast.types;

import ast.Locatable;
import visitor.Visitor;

public class ArrayType extends AbstractType {

    private int size;
    private Type elementType;


    public ArrayType(int size, Type type) {
        this.size = size;
        this.elementType = type;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public void setElementType(Type elementType) {
        this.elementType = elementType;
    }

    public Type getElementType() {
        return elementType;
    }

    public int getSize() {
        return size;
    }


    @Override
    public Type squareBrackets(Type type, Locatable locatable){
        if(type.equals(IntType.getInstance()) || type.equals((CharType.getInstance())))
            return elementType;

        if(type instanceof ErrorType)
            return type;
        return super.squareBrackets(type,locatable);
    }

    @Override
    public int numberOfBytes() {
        return size * elementType.numberOfBytes();
    }


    @Override
    public String toString(){
        return "ArrayType[of:" + elementType.toString()+ ",size:"+size+"]";
    }
    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }
}
