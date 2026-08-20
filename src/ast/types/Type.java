package ast.types;

import ast.ASTNode;
import ast.Locatable;

import java.util.List;

public interface Type extends ASTNode {


    Type cast(Type type, Locatable locatable);
    Type squareBrackets (Type type, Locatable locatable);
    Type arithmetic(Type other, Locatable locatable);

    Type arithmetic(Locatable locatable);

    void mustPromotesTo(Type type, Locatable locatable);

    void mustBeBuiltIn(Locatable locatable);

    Type dot(String field, Locatable locatable);

    Type comparison(Type type, Locatable locatable);

    Type logical(Type type, Locatable locatable);

    Type logical(Locatable locatable);

    void mustBeLogical(Locatable locatable);

    Type parenthesis (List<Type> argumentsType, Locatable locatable);

    int numberOfBytes();

    char suffix();

    Type bigger(Type type, Locatable locatable);
}
