package ast.types;

import ast.Locatable;
import ast.types.Type;
import errorhandler.ErrorHandler;
import visitor.Visitor;

import java.util.List;

public class ErrorType extends AbstractType {

    private String cause;
    private Locatable location;

    public ErrorType(String cause, Locatable location) {
        this.cause = cause;
        this.location = location;
        ErrorHandler.getInstance().addError(this);
    }


    @Override
    public void mustPromotesTo(Type type, Locatable locatable){

    }

    @Override
    public void mustBeBuiltIn(Locatable locatable){

    }

    @Override
    public void mustBeLogical(Locatable locatable) {

    }

    @Override
    public Type parenthesis(List<Type> type, Locatable locatable){
        return this;
    }

    @Override
    public Type squareBrackets(Type type, Locatable locatable){
        return this;
    }

    @Override
    public Type logical(Locatable locatable){

        return this;
    }

    @Override
    public Type logical(Type type, Locatable locatable){

        return this;
    }

    @Override
    public Type comparison(Type type, Locatable locatable){

        return this;
    }
    @Override
    public Type dot(String field, Locatable locatable){

        return this;
    }

    @Override
    public Type bigger(Type type, Locatable locatable){

        return this;
    }


    @Override
    public Type arithmetic(Type other, Locatable locatable){
        return this;
    }

    @Override
    public Type arithmetic(Locatable locatable){
        return this;
    }

    @Override
    public Type cast(Type type,Locatable locatable){
      return this;
    }

    @Override
    public String toString(){
        return "Error en linea " + location.getLine() + " y columna " + location.getColumn() + ": " + cause;
    }

    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }
}
