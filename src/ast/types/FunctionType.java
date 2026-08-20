package ast.types;

import ast.Locatable;
import ast.definitions.VariableDefinition;
import visitor.Visitor;

import java.util.List;

public class FunctionType extends AbstractType {

    private Type returnType;
    private List<VariableDefinition> params;


    public FunctionType(Type returnType, List<VariableDefinition> params) {
        this.returnType = returnType;
        this.params = params;
    }


    public List<VariableDefinition> getParams() {
        return params;
    }

    public void setParams(List<VariableDefinition> params) {
        this.params = params;
    }

    public void setReturnType(Type returnType) {
        this.returnType = returnType;
    }

    public Type getReturnType() {
        return returnType;
    }


    @Override
    public Type parenthesis(List<Type> types, Locatable locatable){
        if(types.size() != params.size()){
            new ErrorType("Numero de parametros distinto al esperado, " + " se esperaban " +
                    params.size() + " y se recibieron " + types.size(), locatable);
        }
        for(int i = 0; i < types.size(); i++){
            types.get(i).mustPromotesTo(params.get(i).getType(), locatable);
        }
        return this.returnType;


    }

    @Override
    public String toString(){
        return "FunctionType con tipo de retorno " + returnType + " y parametros " + params;
    }
    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }

}
