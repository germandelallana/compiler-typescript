package ast.types;

import ast.Locatable;

import java.util.List;


public abstract class AbstractType implements Type {

    @Override
    public void mustPromotesTo(Type type, Locatable locatable) {
        new ErrorType("Tipo " + this.toString() + " no puede promocionar al tipo " + type.toString(), locatable);
    }

    @Override
    public Type arithmetic(Type other, Locatable locatable) {


        return new ErrorType("Operacion aritmetica con tipo " + other.toString() + " no soportada",locatable);
    }

    @Override
    public Type dot(String field, Locatable locatable){

        return new ErrorType("El campo "+ field + " no existe", locatable);
    }
    @Override
    public void mustBeBuiltIn(Locatable locatable){
        new ErrorType("El tipo esperado debe ser built-int type", locatable);
    }

    @Override
    public Type comparison(Type type, Locatable locatable){
        return new ErrorType("El tipo " + this.toString() + " no puede hacer comparaciones con el tipo " + type.toString(),locatable);

    }

    @Override
    public Type arithmetic(Locatable locatable){
        return new ErrorType("Operacion aritmetica no soportada para el tipo " + this.toString(), locatable);
    }

    @Override
    public Type logical(Type type, Locatable locatable){
        return new ErrorType("El tipo " + this.toString() + " no puede hacer operaciones logicas con el tipo " + type.toString(),locatable);

    }

    @Override
    public Type logical(Locatable locatable){
        return new ErrorType("El tipo " + this.toString() + " no soporta operaciones logicas" ,locatable);

    }

    @Override
    public Type squareBrackets(Type type, Locatable locatable){
        return new ErrorType("No se se soporta la operacion de corchetes con el tipo " + this.toString() ,locatable);
    }

    @Override
    public void mustBeLogical(Locatable locatable){
        new ErrorType("El tipo " + this.toString() + " no soporta operaciones logicas",locatable);
    }

    @Override
   public Type parenthesis (List<Type> argumentsType, Locatable locatable){
        return new ErrorType("No se soporta la operacion de parenteis con el tipo " + this.toString(),locatable);

    }

    @Override
    public Type cast(Type type, Locatable locatable){
        return new ErrorType("No se soporta la operacion cast de tipo " + this.toString() + " a tipo " + type.toString(),locatable);

    }


    @Override
    public Type bigger(Type type, Locatable locatable){
        return new ErrorType("No se soporta la operacion bigger con el tipo " + this.toString() + " y el tipo " + type.toString()
                ,locatable);

    }

    @Override
    public int numberOfBytes(){
        throw new UnsupportedOperationException("Operacion numberOfBytes no soportada para el tipo "
                + this.toString() + " no se deberia haber llegado a este punto");

    }


    @Override
    public char suffix(){
        throw new UnsupportedOperationException("Operacion suffix no soportada para el tipo " + this.toString());
    }


}
