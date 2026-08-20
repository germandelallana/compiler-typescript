// Generated from C:/Users/Usuario/Desktop/UNIOVI/SEXTO CURSO/DLP/dlp-compiler/src/parser/TSmm.g4 by ANTLR 4.13.1
package parser;

import ast.expressions.*;
import ast.definitions.*;
import ast.statements.*;
import ast.types.*;
import ast.*;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link TSmmParser}.
 */
public interface TSmmListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link TSmmParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(TSmmParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(TSmmParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSmmParser#definition_of_main}.
	 * @param ctx the parse tree
	 */
	void enterDefinition_of_main(TSmmParser.Definition_of_mainContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#definition_of_main}.
	 * @param ctx the parse tree
	 */
	void exitDefinition_of_main(TSmmParser.Definition_of_mainContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSmmParser#definitions}.
	 * @param ctx the parse tree
	 */
	void enterDefinitions(TSmmParser.DefinitionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#definitions}.
	 * @param ctx the parse tree
	 */
	void exitDefinitions(TSmmParser.DefinitionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSmmParser#func_definition}.
	 * @param ctx the parse tree
	 */
	void enterFunc_definition(TSmmParser.Func_definitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#func_definition}.
	 * @param ctx the parse tree
	 */
	void exitFunc_definition(TSmmParser.Func_definitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSmmParser#params}.
	 * @param ctx the parse tree
	 */
	void enterParams(TSmmParser.ParamsContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#params}.
	 * @param ctx the parse tree
	 */
	void exitParams(TSmmParser.ParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSmmParser#var_definitions}.
	 * @param ctx the parse tree
	 */
	void enterVar_definitions(TSmmParser.Var_definitionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#var_definitions}.
	 * @param ctx the parse tree
	 */
	void exitVar_definitions(TSmmParser.Var_definitionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSmmParser#statements}.
	 * @param ctx the parse tree
	 */
	void enterStatements(TSmmParser.StatementsContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#statements}.
	 * @param ctx the parse tree
	 */
	void exitStatements(TSmmParser.StatementsContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSmmParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(TSmmParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(TSmmParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSmmParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(TSmmParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(TSmmParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSmmParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterArguments(TSmmParser.ArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitArguments(TSmmParser.ArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSmmParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(TSmmParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(TSmmParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSmmParser#record_fields}.
	 * @param ctx the parse tree
	 */
	void enterRecord_fields(TSmmParser.Record_fieldsContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#record_fields}.
	 * @param ctx the parse tree
	 */
	void exitRecord_fields(TSmmParser.Record_fieldsContext ctx);
	/**
	 * Enter a parse tree produced by {@link TSmmParser#type_simple}.
	 * @param ctx the parse tree
	 */
	void enterType_simple(TSmmParser.Type_simpleContext ctx);
	/**
	 * Exit a parse tree produced by {@link TSmmParser#type_simple}.
	 * @param ctx the parse tree
	 */
	void exitType_simple(TSmmParser.Type_simpleContext ctx);
}