package codegen;

import ast.types.CharType;
import ast.types.IntType;
import ast.types.NumberType;
import ast.types.Type;

import java.io.IOException;
import java.io.PrintWriter;

public class CodeGenerator {

    private PrintWriter out;
    private int labels = 0;

    public CodeGenerator(String outputFilename, String sourceFilename) {

        try{

            this.out = new PrintWriter(outputFilename);
        }catch(IOException e){
            System.err.println("Error oppening the file " + outputFilename+".");
            System.exit(-1);
        }
        this.source(sourceFilename); //#source "input.txt"
    }

    public void load(Type type) {
        out.println("\tload" + type.suffix());
        out.flush();
    }

    private void source(String sourceFilename) {
        out.println("\n#source\t\""+sourceFilename+"\"\n");
        out.flush();
    }

    public void convertTo(Type from, Type to) {
        if (from.suffix() == to.suffix()) {
            return;
        }

        //  char a int o number
        if (from.equals(CharType.getInstance())) {
            out.println("\tb2i");
            if (to.equals(NumberType.getInstance())) {
                out.println("\ti2f");
            }
            return;
        }

        // int a char o number
        if (from.equals(IntType.getInstance())) {
            if (to.equals(CharType.getInstance())) {
                out.println("\ti2b");
            } else if (to.equals(NumberType.getInstance())) {
                out.println("\ti2f");
            }
            return;
        }

        // number a int o Char
        if (from.equals(NumberType.getInstance())) {
            if (to.equals(IntType.getInstance())) {
                out.println("\tf2i");
            } else if (to.equals(CharType.getInstance())) {
                out.println("\tf2i");
                out.println("\ti2b");
            }
        }
    }

    public void store(Type type) {
        out.println("\tstore"+type.suffix());
        out.flush();
    }

    public void mainInvocation(){
        out.println("");
        out.println("' Invocation to the main function");
        out.println("call main");
        this.halt();
        out.flush();
    }

    public void halt() {
        out.println("halt\n");
        out.flush();
    }

    public void call(String function) {
        out.println("\tcall\t"+ function);
        out.flush();
    }

    public void line(int line) {
        out.println("\n#line\t"+line);
        out.flush();
    }

    public void in(Type type) {
        out.println("\tin"+type.suffix());
        out.flush();
    }

    public void out(Type type) {
        out.println("\tout"+type.suffix());
        out.flush();
    }

    public void pop(Type type) {
        out.println("\tpop" +type.suffix());
        out.flush();
    }

    public void pusha (int offset) {
        out.println("\tpusha\t" + offset);
        out.flush();
    }

    public void pushi(int value) {
        out.println("\tpushi\t" + value);
        out.flush();
    }

    public void pushb(char value) {
        out.println("\tpushb\t" + (int)value);
        out.flush();
    }

    public void pushf(Number value) {
        out.println("\tpushf\t" + value);
        out.flush();
    }

    public void pushBP() {
        out.println("\tpush\tbp");
        out.flush();
    }

    public void addi() {
        out.println("\taddi");
        out.flush();
    }
    public void add(Type type) {
        out.println("\tadd" + type.suffix());
        out.flush();
    }

    public void sub(Type type) {
        out.println("\tsub" + type.suffix());
        out.flush();
    }

    public void mul(Type type) {
        out.println("\tmul" + type.suffix());
        out.flush();
    }

    public void div(Type type) {
        out.println("\tdiv" + type.suffix());
        out.flush();
    }

    public void mod(Type type) {
        out.println("\tmod" + type.suffix());
        out.flush();
    }


    public void arithmetic(String operator, Type type) {
        switch (operator) {
            case "+":
                add(type);
                break;
            case "-":
                sub(type);
                break;
            case "*":
                mul(type);
                break;
            case "/":
                div(type);
                break;
            case "%":
                mod(type);
                break;
        }
    }

    public void muli() {
        out.println("\tmuli");
        out.flush();
    }


    public void gt(Type type) {
        out.println("\tgt" + type.suffix());
        out.flush();
    }

    public void lt(Type type) {
        out.println("\tlt" + type.suffix());
        out.flush();
    }

    public void ge(Type type) {
        out.println("\tge" + type.suffix());
        out.flush();
    }

    public void le(Type type) {
        out.println("\tle" + type.suffix());
        out.flush();
    }

    public void eq(Type type) {
        out.println("\teq" + type.suffix());
        out.flush();
    }

    public void ne(Type type) {
        out.println("\tne" + type.suffix());
        out.flush();
    }

    public void comparative(String operator, Type type) {
        switch (operator) {
            case "<":
                lt(type);
                break;
            case ">":
                gt(type);
                break;
            case "==":
                eq(type);
                break;
            case "<=":
                le(type);
                break;
            case ">=":
                ge(type);
                break;
            case "!=":
                ne(type);
                break;
        }


    }

    public void logical(String operator) {
        if (operator.equals("&&")) {
            and();
        } else if (operator.equals("||")) {
            or();
        }
    }

    public void and() {
        out.println("\tand");
        out.flush();
    }

    public void or() {
        out.println("\tor");
        out.flush();
    }

    public void not() {
        out.println("\tnot");
        out.flush();
    }

    public String nextLabel(){
        return "label" + this.labels++;

    }


    public void label(String label) {
        out.println(" "+label+":");
        out.flush();
    }

    //Salta si es 0 (falso)
    public void jz(String label) {
        out.println("\tjz\t" + label);
        out.flush();
    }

    // distinto de 0 es verdadero
    public void jnz(String label) {
        out.println("\tjnz\t" + label);
        out.flush();
    }

    public void jmp(String label) {
        out.println("\tjmp " + label);
        out.flush();
    }

    public void comment(String comment) {

        out.println("\t'" + comment);
            out.flush();

    }

    public void function(String name) {
        out.println("\n"+" " +name+":");
        out.flush();
    }

    public void enter(int size) {
        out.println("\tenter\t"+size);
        out.flush();
    }


    public void ret(int bytesReturn, int bytesLocalSum, int bytesParams) {
        out.println("\tret " + bytesReturn + ", " + bytesLocalSum + ", " + bytesParams);
        out.flush();
    }


}
