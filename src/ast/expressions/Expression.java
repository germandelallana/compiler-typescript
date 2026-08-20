package ast.expressions;

import ast.Locatable;
import ast.types.Type;

public interface Expression extends Locatable {

    void setLValue(boolean lValue);

    boolean getLValue();

    Type getType();

    void setType(Type type);
}
