package ast.types;

import ast.Locatable;
import visitor.Visitor;

public class NumberType extends AbstractType{


    private static NumberType instance = new NumberType();

    public static NumberType getInstance() {
        return instance;
    }

    private NumberType(){}


    @Override
    public void mustPromotesTo(Type type, Locatable locatable){
        if(type != this && !(type instanceof ErrorType)){
            super.mustPromotesTo(type, locatable);
        }
    }


    @Override
    public void mustBeBuiltIn(Locatable locatable){

    }


    @Override
    public Type cast(Type type,Locatable locatable){
        if(type.equals(this) || type.equals(NumberType.getInstance()) || type.equals(IntType.getInstance()) || type instanceof ErrorType){
            return type;
        }
        return super.cast(type, locatable);
    }


    @Override
    public Type arithmetic(Locatable locatable){
        return this;
    }


    @Override
    public Type arithmetic(Type type, Locatable locatable){
        if(type instanceof ErrorType)
            return type;


        if(type.equals(IntType.getInstance()) || type.equals(this) || type.equals(CharType.getInstance())){
            return this;
        }
        return super.arithmetic(type, locatable);
    }

    @Override
    public int numberOfBytes() {
        return 4;
    }


    @Override
    public char suffix(){
        return 'f';
    }


    @Override
    public Type bigger(Type type, Locatable locatable){
        if(type.equals(NumberType.getInstance()) || type.equals(IntType.getInstance()) || type.equals(CharType.getInstance())){
            return this;
        }

        if(type instanceof ErrorType){
            return type;
        }
        return super.bigger(type, locatable);

    }


    @Override
    public Type comparison(Type type, Locatable locatable){
        if(type.equals(IntType.getInstance()) || type.equals(this) || type.equals(CharType.getInstance()))
            return IntType.getInstance();
        if(type instanceof ErrorType)
            return type;
        return super.comparison(type, locatable);
    }

    @Override
    public String toString(){
        return "NumberType";
    }
    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }
}
