package ast.definitions;

import ast.AbstractLocatable;
import ast.statements.Statement;
import ast.types.Type;
import visitor.Visitor;

import java.util.ArrayList;
import java.util.List;

public class FunctionDefinition extends AbstractDefinition {


    private int bytesLocalSum;

    private List<Statement> statements = new ArrayList<>();

    public FunctionDefinition(int line, int column, String name, Type type, List<Statement> statements){
        super(line,column, type, name);

        this.statements = statements;

    }




    public void setStatements(List<Statement> statements) {
        this.statements = statements;
    }

    public List<Statement> getStatements() {
        return statements;
    }



    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }

    public int bytesLocalSum() {
        return bytesLocalSum;
    }

    public void bytesLocalSum(int bytesLocalSum){
        this.bytesLocalSum = bytesLocalSum;
    }
}
