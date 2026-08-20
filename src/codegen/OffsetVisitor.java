package codegen;

import ast.definitions.FunctionDefinition;
import ast.definitions.RecordField;
import ast.definitions.VariableDefinition;
import ast.statements.Statement;
import ast.types.FunctionType;
import ast.types.RecordType;
import visitor.AbstractVisitor;

public class OffsetVisitor extends AbstractVisitor<Void, Void> {

    int bytesGlobalSum = 0;
    int localBytesSum = 0;

    @Override
    public Void visit(FunctionType functionType, Void param) {
        int paramBytesSum = 4; // los parámetros empiezan siempre en BP + 4

        // recorremos al revés para MAPL parametros
        for (int i = functionType.getParams().size() - 1; i >= 0; i--) {
            VariableDefinition p = functionType.getParams().get(i);

            p.setOffset(paramBytesSum);
            paramBytesSum += p.getType().numberOfBytes();

            // vamos directos al tipo por si es un Record o Array no hacemos p.accept(this,param) lo puenteamos
            p.getType().accept(this, param);
        }
        return null;
    }

    @Override
    public Void visit(FunctionDefinition functionDefinition, Void param) {
        //int oldLocalBytesSum = localBytesSum;
        localBytesSum = 0;

        functionDefinition.getType().accept(this, param);

        if (functionDefinition.getStatements() != null) {
            for (Statement stmt : functionDefinition.getStatements()) {
                stmt.accept(this, param);
            }
        }

        functionDefinition.bytesLocalSum(localBytesSum);
        //localBytesSum = oldLocalBytesSum;
        return null;
    }

    @Override
    public Void visit(VariableDefinition variableDefinition, Void param) {
        super.visit(variableDefinition, param);

        //  globales
        if (variableDefinition.getScope() == 0) {
            variableDefinition.setOffset(bytesGlobalSum);
            bytesGlobalSum += variableDefinition.getType().numberOfBytes();
        } else {
            //  locales scope 1
            localBytesSum += variableDefinition.getType().numberOfBytes();
            variableDefinition.setOffset(-localBytesSum); // negativo para la pila
        }
        return null;
    }



    @Override
    public Void visit(RecordType recordType, Void param) {
        int fieldsOffset = 0;
        for (RecordField field : recordType.getFields()) {
            field.setOffset(fieldsOffset);
            fieldsOffset += field.getType().numberOfBytes();
            field.accept(this, param);
        }
        return null;
    }
}