package errorhandler;

import ast.types.ErrorType;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

public class ErrorHandler {

    private List<ErrorType> errors = new ArrayList<ErrorType>();

    private static final ErrorHandler instance = new ErrorHandler();


    private  ErrorHandler(){}


    public static ErrorHandler getInstance() {
        return instance;
    }

    public boolean anyError(){

        return !errors.isEmpty();
    }

    public void showErrors(PrintStream printStream){
        errors.forEach(error -> printStream.println(error.toString()));
    }

    public void addError(ErrorType error){

        errors.add(error);
    }
}
