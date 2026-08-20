package ast.types;

import ast.Locatable;
import visitor.Visitor;

public class CharType extends AbstractType{


    private static CharType instance = new CharType();

    public static CharType getInstance() {
        return instance;
    }

    private CharType(){}


    @Override
    public Type cast(Type type,Locatable locatable){
        if(type.equals(this) || type.equals(NumberType.getInstance()) || type.equals(IntType.getInstance()) || type instanceof ErrorType){
            return type;
        }
        return super.cast(type, locatable);
    }
    @Override
    public void mustPromotesTo(Type type, Locatable locatable){
        if(type != this  && type != IntType.getInstance() && type != NumberType.getInstance() && !(type instanceof ErrorType)){
            super.mustPromotesTo(type, locatable);
        }

    }

    @Override
    public void mustBeBuiltIn(Locatable locatable){

    }

    @Override
    public Type comparison(Type type, Locatable locatable){
        if(type.equals(IntType.getInstance()) || type.equals(this) || type.equals(NumberType.getInstance()))
            return IntType.getInstance();

        if(type instanceof ErrorType)
            return type;
        return super.comparison(type, locatable);
    }

    @Override
    public int numberOfBytes() {
        return 1;
    }

    @Override
    public Type arithmetic(Type type, Locatable locatable){
        if(type instanceof ErrorType){
            return type;
        }

        if(type.equals(this)){
            return IntType.getInstance();
        }else if(type.equals(IntType.getInstance())){
            return IntType.getInstance();
        }else if(type.equals(NumberType.getInstance())){
            return NumberType.getInstance();
        }else{
            return super.arithmetic(type, locatable);
        }

    }


    @Override
    public Type arithmetic(Locatable locatable){
        return IntType.getInstance();
    }

    @Override
    public Type logical(Type type, Locatable locatable){
        if(type.equals(this) ||type.equals(IntType.getInstance()))
            return IntType.getInstance();

        if(type instanceof ErrorType)
            return type;

        return super.logical(type, locatable);
    }

    @Override
    public Type logical(Locatable locatable){

        return IntType.getInstance();
    }


    @Override
    public void mustBeLogical(Locatable locatable){

    }

    @Override
    public char suffix(){
        return 'b';
    }


    @Override
    public Type bigger(Type type, Locatable locatable){
        if(type instanceof CharType){
            return this;
        }
        if(type instanceof NumberType){
            return NumberType.getInstance();
        }
        if(type instanceof IntType){
            return IntType.getInstance();
        }
        if(type instanceof ErrorType){
            return type;
        }
        return super.bigger(type, locatable);

    }

    @Override
    public String toString(){
        return "CharType";
    }
    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }
}
