package ast.types;

import ast.Locatable;
import visitor.Visitor;

public class IntType extends AbstractType{


    private static IntType instance = new IntType();

    public static IntType getInstance() {
        return instance;
    }

    private IntType(){}

    @Override
    public Type arithmetic(Type type, Locatable locatable){
        if(type instanceof ErrorType)
            return type;
        if(type.equals(this) || type.equals(CharType.getInstance())){
            return IntType.getInstance();
        }

        if(type.equals(NumberType.getInstance())){
            return NumberType.getInstance();
        }
        return super.arithmetic(type, locatable);


    }



    @Override
    public Type cast(Type type,Locatable locatable){
        if(type.equals(this) || type.equals(NumberType.getInstance()) || type.equals(CharType.getInstance()) || type instanceof ErrorType){
            return type;
        }
        return super.cast(type, locatable);
    }

    @Override
    public Type arithmetic(Locatable locatable){
        return this;
    }

    @Override
    public void mustPromotesTo(Type type, Locatable locatable){
        if(type != this  && type != NumberType.getInstance() && !(type instanceof ErrorType)){
            super.mustPromotesTo(type, locatable);
        }
    }

    @Override
    public void mustBeBuiltIn(Locatable locatable){

    }

    @Override
    public void mustBeLogical(Locatable locatable){

    }

    @Override
    public Type logical(Locatable locatable){

        return this;
    }

    @Override
    public Type logical(Type type, Locatable locatable){
        if(type.equals(this) || type instanceof ErrorType)
            return type;
        return super.logical(type, locatable);
    }



    @Override
    public Type comparison(Type type, Locatable locatable){
        if(type.equals(CharType.getInstance()) || type.equals(this) || type.equals(NumberType.getInstance()))
            return IntType.getInstance();

        if(type instanceof ErrorType)
            return type;
        return super.comparison(type, locatable);
    }

    @Override
    public Type bigger(Type type, Locatable locatable){
        if(type.equals(IntType.getInstance()) || type.equals(IntType.getInstance())){
            return this;
        }
        if(type.equals(NumberType.getInstance())){
            return NumberType.getInstance();
        }

        if(type instanceof ErrorType){
            return type;
        }
        return super.bigger(type, locatable);

    }

    @Override
    public int numberOfBytes() {
        return 2;
    }


    @Override
    public char suffix(){
        return 'i';
    }


    @Override
    public String toString(){
        return "IntType";
    }

    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }
}
