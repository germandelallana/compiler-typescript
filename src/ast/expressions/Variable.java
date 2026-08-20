package ast.expressions;

import ast.definitions.Definition;
import visitor.Visitor;

public class Variable extends AbstractExpression{

    private String name;


    private Definition definition;

    public Variable(int line, int column, String name) {
        super(line, column);
        this.name = name;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void setDefinition (Definition definition){
        this.definition = definition;
    }

    public Definition getDefinition(){
        return this.definition;
    }


    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }

    @Override
    public String toString(){
        return "Variable " + name +" definicion asociada " + definition;
    }
}
