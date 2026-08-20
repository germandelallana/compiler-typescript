package ast.types;

import ast.Locatable;
import ast.definitions.RecordField;
import visitor.Visitor;

import java.util.ArrayList;
import java.util.List;

public class RecordType extends AbstractType{


    private List<RecordField> fields = new ArrayList<>();


    public RecordType(List<RecordField> fields){
        this.fields = fields;

    }

    public void setFields(List<RecordField> fields) {
        this.fields = fields;
    }

    public List<RecordField> getFields() {
        return fields;
    }


    public RecordField getField(String field) {
        for (RecordField recordField : fields) {
            if (recordField.getName().equals(field))
                return recordField;
        }
        throw new IllegalStateException("No hay un campo con nombre " + field);
    }

    @Override
    public Type dot(String field, Locatable locatable){

        for(RecordField recordField: fields){
            if(field.equals(recordField.getName())){
                return recordField.getType();
            }
        }
        return super.dot(field, locatable);
    }

    @Override
    public int numberOfBytes() {
        int sumOfBytes = 0;
        for(RecordField field: fields){
            sumOfBytes +=  field.getType().numberOfBytes();
        }
        return sumOfBytes;
    }

    @Override
    public String toString(){
        StringBuilder str = new StringBuilder();
        str.append("RecordType[fields:");
        for(int i=0; i < fields.size(); i++){
            if(i == fields.size()-1 || i == 0){
                str.append(fields.get(i).toString());
            }else{
                str.append(","+fields.get(i).toString());
            }
        }
        str.append("]");
        return  str.toString();
    }
    @Override
    public <PT, RT> RT accept(Visitor<PT, RT> v, PT param) {
        return v.visit(this, param);
    }
}
