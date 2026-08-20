// Generated from C:/Users/Usuario/Desktop/UNIOVI/SEXTO CURSO/DLP/dlp-compiler/src/parser/TSmm.g4 by ANTLR 4.13.1
package parser;

import ast.expressions.*;
import ast.definitions.*;
import ast.statements.*;
import ast.types.*;
import ast.*;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link TSmmParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface TSmmVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link TSmmParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(TSmmParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSmmParser#definition_of_main}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinition_of_main(TSmmParser.Definition_of_mainContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSmmParser#definitions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinitions(TSmmParser.DefinitionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSmmParser#func_definition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunc_definition(TSmmParser.Func_definitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSmmParser#params}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParams(TSmmParser.ParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSmmParser#var_definitions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVar_definitions(TSmmParser.Var_definitionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSmmParser#statements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatements(TSmmParser.StatementsContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSmmParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(TSmmParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSmmParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(TSmmParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSmmParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArguments(TSmmParser.ArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSmmParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(TSmmParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSmmParser#record_fields}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRecord_fields(TSmmParser.Record_fieldsContext ctx);
	/**
	 * Visit a parse tree produced by {@link TSmmParser#type_simple}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_simple(TSmmParser.Type_simpleContext ctx);
}