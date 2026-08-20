package semantic;

import ast.definitions.Definition;
import ast.definitions.FunctionDefinition;
import ast.definitions.RecordField;
import ast.definitions.VariableDefinition;
import ast.expressions.Variable;
import ast.types.RecordType;
import ast.types.ErrorType;
import symboltable.SymbolTable;
import visitor.AbstractVisitor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class IdentificationVisitor extends AbstractVisitor<Void, Void> {


    private SymbolTable table = new SymbolTable();

    @Override
    public Void visit(VariableDefinition variableDefinition, Void param){
        super.visit(variableDefinition, param);

        if(!table.insert(variableDefinition)){
            new ErrorType("Definicion de variable " + variableDefinition.getName() + " repetida", variableDefinition);
        }

        return null;

    }


    @Override
    public Void visit(FunctionDefinition functionDefinition, Void param){

        if(table.insert(functionDefinition)){
            table.set();
            super.visit(functionDefinition, param);
            table.reset();
        }else{
            new ErrorType("Definicion de funcion " + functionDefinition.getName() + " repetida", functionDefinition);
        }
        return null;

    }

    @Override
    public Void visit(Variable variable, Void param){
        super.visit(variable, param);

        Definition def = table.find(variable.getName());
        if(def !=null) {

            variable.setDefinition(def);
        }else{
             variable.setDefinition(new VariableDefinition(variable.getLine(), variable.getColumn(), new ErrorType("Variable " + variable.getName() + " no definida", variable), variable.getName()));
        }
        return null;

    }


    @Override
    public Void visit(RecordType recordType, Void param){
        super.visit(recordType, param);

        Set<String> visitados = new HashSet<>();

        for (RecordField field : recordType.getFields()) {

            if (!visitados.add(field.getName())) {
                new ErrorType("RecordField " + field.getName() + " repetida", field);
            }
        }
        return null;

    }
}
