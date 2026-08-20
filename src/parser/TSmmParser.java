// Generated from C:/Users/Usuario/Desktop/UNIOVI/SEXTO CURSO/DLP/dlp-compiler/src/parser/TSmm.g4 by ANTLR 4.13.1
package parser;

import ast.expressions.*;
import ast.definitions.*;
import ast.statements.*;
import ast.types.*;
import ast.*;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class TSmmParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, T__22=23, T__23=24, 
		T__24=25, T__25=26, T__26=27, T__27=28, T__28=29, T__29=30, T__30=31, 
		T__31=32, T__32=33, T__33=34, T__34=35, T__35=36, T__36=37, T__37=38, 
		T__38=39, WHITES=40, COMMENT_MULTILINE=41, COMMENT_LINE=42, INT_CONSTANT=43, 
		REAL_CONSTANT=44, CHAR_CONSTANT=45, ID=46;
	public static final int
		RULE_program = 0, RULE_definition_of_main = 1, RULE_definitions = 2, RULE_func_definition = 3, 
		RULE_params = 4, RULE_var_definitions = 5, RULE_statements = 6, RULE_block = 7, 
		RULE_expression = 8, RULE_arguments = 9, RULE_type = 10, RULE_record_fields = 11, 
		RULE_type_simple = 12;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "definition_of_main", "definitions", "func_definition", "params", 
			"var_definitions", "statements", "block", "expression", "arguments", 
			"type", "record_fields", "type_simple"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'function'", "'main'", "'('", "')'", "':'", "'void'", "'{'", "'}'", 
			"','", "'let'", "';'", "'while'", "'if'", "'else'", "'input'", "'log'", 
			"'='", "'return'", "'['", "']'", "'.'", "'as'", "'-'", "'!'", "'*'", 
			"'/'", "'%'", "'+'", "'>'", "'>='", "'<'", "'<='", "'!='", "'=='", "'&&'", 
			"'||'", "'int'", "'char'", "'number'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, "WHITES", "COMMENT_MULTILINE", "COMMENT_LINE", 
			"INT_CONSTANT", "REAL_CONSTANT", "CHAR_CONSTANT", "ID"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "TSmm.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public TSmmParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public Program ast;
		public List<Definition> defs = new ArrayList<>();
		public DefinitionsContext definitions;
		public Definition_of_mainContext definition_of_main;
		public Definition_of_mainContext definition_of_main() {
			return getRuleContext(Definition_of_mainContext.class,0);
		}
		public TerminalNode EOF() { return getToken(TSmmParser.EOF, 0); }
		public List<DefinitionsContext> definitions() {
			return getRuleContexts(DefinitionsContext.class);
		}
		public DefinitionsContext definitions(int i) {
			return getRuleContext(DefinitionsContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(31);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(26);
					((ProgramContext)_localctx).definitions = definitions();
					_localctx.defs.addAll(((ProgramContext)_localctx).definitions.ast);
					}
					} 
				}
				setState(33);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			}
			setState(34);
			((ProgramContext)_localctx).definition_of_main = definition_of_main();
			_localctx.defs.add(((ProgramContext)_localctx).definition_of_main.ast);
			 ((ProgramContext)_localctx).ast =  new Program(_localctx.defs);
			setState(37);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Definition_of_mainContext extends ParserRuleContext {
		public FunctionDefinition ast;
		public List<Statement> stmts = new ArrayList<Statement>();
		public Token M;
		public Var_definitionsContext var_definitions;
		public StatementsContext statements;
		public List<Var_definitionsContext> var_definitions() {
			return getRuleContexts(Var_definitionsContext.class);
		}
		public Var_definitionsContext var_definitions(int i) {
			return getRuleContext(Var_definitionsContext.class,i);
		}
		public List<StatementsContext> statements() {
			return getRuleContexts(StatementsContext.class);
		}
		public StatementsContext statements(int i) {
			return getRuleContext(StatementsContext.class,i);
		}
		public Definition_of_mainContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_definition_of_main; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterDefinition_of_main(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitDefinition_of_main(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitDefinition_of_main(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Definition_of_mainContext definition_of_main() throws RecognitionException {
		Definition_of_mainContext _localctx = new Definition_of_mainContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_definition_of_main);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(39);
			match(T__0);
			setState(40);
			((Definition_of_mainContext)_localctx).M = match(T__1);
			setState(41);
			match(T__2);
			setState(42);
			match(T__3);
			setState(43);
			match(T__4);
			setState(44);
			match(T__5);
			setState(45);
			match(T__6);
			setState(51);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__9) {
				{
				{
				setState(46);
				((Definition_of_mainContext)_localctx).var_definitions = var_definitions();
				_localctx.stmts.addAll(((Definition_of_mainContext)_localctx).var_definitions.ast);
				}
				}
				setState(53);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(59);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 131941420871688L) != 0)) {
				{
				{
				setState(54);
				((Definition_of_mainContext)_localctx).statements = statements();
				_localctx.stmts.addAll(((Definition_of_mainContext)_localctx).statements.ast);
				}
				}
				setState(61);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(62);
			match(T__7);
			((Definition_of_mainContext)_localctx).ast =  new FunctionDefinition(((Definition_of_mainContext)_localctx).M.getLine(), ((Definition_of_mainContext)_localctx).M.getCharPositionInLine()+1, (((Definition_of_mainContext)_localctx).M!=null?((Definition_of_mainContext)_localctx).M.getText():null), new FunctionType(VoidType.getInstance(), new ArrayList<VariableDefinition>()),
			   _localctx.stmts);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefinitionsContext extends ParserRuleContext {
		public List<Definition> ast = new ArrayList<Definition>();
		public Var_definitionsContext var_definitions;
		public Func_definitionContext func_definition;
		public Var_definitionsContext var_definitions() {
			return getRuleContext(Var_definitionsContext.class,0);
		}
		public Func_definitionContext func_definition() {
			return getRuleContext(Func_definitionContext.class,0);
		}
		public DefinitionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_definitions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterDefinitions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitDefinitions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitDefinitions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefinitionsContext definitions() throws RecognitionException {
		DefinitionsContext _localctx = new DefinitionsContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_definitions);
		try {
			setState(71);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__9:
				enterOuterAlt(_localctx, 1);
				{
				setState(65);
				((DefinitionsContext)_localctx).var_definitions = var_definitions();
				_localctx.ast.addAll(((DefinitionsContext)_localctx).var_definitions.ast);
				}
				break;
			case T__0:
				enterOuterAlt(_localctx, 2);
				{
				setState(68);
				((DefinitionsContext)_localctx).func_definition = func_definition();
				_localctx.ast.add(((DefinitionsContext)_localctx).func_definition.ast);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Func_definitionContext extends ParserRuleContext {
		public FunctionDefinition ast;
		public List<Statement> stmts1 = new ArrayList<>();
		public List<Statement> stmts2 = new ArrayList<>();
		public List<Statement> stmts3 = new ArrayList<>();
		public List<Statement> stmts4 = new ArrayList<>();
		public Token ID1;
		public ParamsContext p1;
		public Type_simpleContext t1;
		public Var_definitionsContext v1;
		public StatementsContext s1;
		public Token ID2;
		public ParamsContext p2;
		public Var_definitionsContext v2;
		public StatementsContext s2;
		public Token ID3;
		public Type_simpleContext t2;
		public Var_definitionsContext v3;
		public StatementsContext s3;
		public Token ID4;
		public Var_definitionsContext v4;
		public StatementsContext s4;
		public TerminalNode ID() { return getToken(TSmmParser.ID, 0); }
		public ParamsContext params() {
			return getRuleContext(ParamsContext.class,0);
		}
		public Type_simpleContext type_simple() {
			return getRuleContext(Type_simpleContext.class,0);
		}
		public List<StatementsContext> statements() {
			return getRuleContexts(StatementsContext.class);
		}
		public StatementsContext statements(int i) {
			return getRuleContext(StatementsContext.class,i);
		}
		public List<Var_definitionsContext> var_definitions() {
			return getRuleContexts(Var_definitionsContext.class);
		}
		public Var_definitionsContext var_definitions(int i) {
			return getRuleContext(Var_definitionsContext.class,i);
		}
		public Func_definitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_func_definition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterFunc_definition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitFunc_definition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitFunc_definition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Func_definitionContext func_definition() throws RecognitionException {
		Func_definitionContext _localctx = new Func_definitionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_func_definition);
		int _la;
		try {
			setState(178);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,12,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(73);
				match(T__0);
				setState(74);
				((Func_definitionContext)_localctx).ID1 = match(ID);
				setState(75);
				match(T__2);
				setState(76);
				((Func_definitionContext)_localctx).p1 = params();
				setState(77);
				match(T__3);
				setState(78);
				match(T__4);
				setState(79);
				((Func_definitionContext)_localctx).t1 = type_simple();
				setState(80);
				match(T__6);
				setState(86);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__9) {
					{
					{
					{
					setState(81);
					((Func_definitionContext)_localctx).v1 = var_definitions();
					_localctx.stmts1.addAll(((Func_definitionContext)_localctx).v1.ast);
					}
					}
					}
					setState(88);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(94);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 131941420871688L) != 0)) {
					{
					{
					setState(89);
					((Func_definitionContext)_localctx).s1 = statements();
					_localctx.stmts1.addAll(((Func_definitionContext)_localctx).s1.ast);
					}
					}
					setState(96);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(97);
				match(T__7);
				((Func_definitionContext)_localctx).ast =  new FunctionDefinition(((Func_definitionContext)_localctx).ID1.getLine(), ((Func_definitionContext)_localctx).ID1.getCharPositionInLine()+1,
				                (((Func_definitionContext)_localctx).ID1!=null?((Func_definitionContext)_localctx).ID1.getText():null), new FunctionType(((Func_definitionContext)_localctx).t1.ast, ((Func_definitionContext)_localctx).p1.ast),_localctx.stmts1);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(100);
				match(T__0);
				setState(101);
				((Func_definitionContext)_localctx).ID2 = match(ID);
				setState(102);
				match(T__2);
				setState(103);
				((Func_definitionContext)_localctx).p2 = params();
				setState(104);
				match(T__3);
				setState(105);
				match(T__4);
				setState(106);
				match(T__5);
				setState(107);
				match(T__6);
				setState(113);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__9) {
					{
					{
					{
					setState(108);
					((Func_definitionContext)_localctx).v2 = var_definitions();
					_localctx.stmts2.addAll(((Func_definitionContext)_localctx).v2.ast);
					}
					}
					}
					setState(115);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(121);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 131941420871688L) != 0)) {
					{
					{
					setState(116);
					((Func_definitionContext)_localctx).s2 = statements();
					_localctx.stmts2.addAll(((Func_definitionContext)_localctx).s2.ast);
					}
					}
					setState(123);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(124);
				match(T__7);
				((Func_definitionContext)_localctx).ast =  new FunctionDefinition(((Func_definitionContext)_localctx).ID2.getLine(), ((Func_definitionContext)_localctx).ID2.getCharPositionInLine()+1, (((Func_definitionContext)_localctx).ID2!=null?((Func_definitionContext)_localctx).ID2.getText():null), new FunctionType(VoidType.getInstance(),((Func_definitionContext)_localctx).p2.ast),_localctx.stmts2);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(127);
				match(T__0);
				setState(128);
				((Func_definitionContext)_localctx).ID3 = match(ID);
				setState(129);
				match(T__2);
				setState(130);
				match(T__3);
				setState(131);
				match(T__4);
				setState(132);
				((Func_definitionContext)_localctx).t2 = type_simple();
				setState(133);
				match(T__6);
				setState(139);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__9) {
					{
					{
					{
					setState(134);
					((Func_definitionContext)_localctx).v3 = var_definitions();
					_localctx.stmts3.addAll(((Func_definitionContext)_localctx).v3.ast);
					}
					}
					}
					setState(141);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(147);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 131941420871688L) != 0)) {
					{
					{
					setState(142);
					((Func_definitionContext)_localctx).s3 = statements();
					_localctx.stmts3.addAll(((Func_definitionContext)_localctx).s3.ast);
					}
					}
					setState(149);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(150);
				match(T__7);
				((Func_definitionContext)_localctx).ast =  new FunctionDefinition(((Func_definitionContext)_localctx).ID3.getLine(), ((Func_definitionContext)_localctx).ID3.getCharPositionInLine()+1,
				                                  (((Func_definitionContext)_localctx).ID3!=null?((Func_definitionContext)_localctx).ID3.getText():null), new FunctionType(((Func_definitionContext)_localctx).t2.ast, new ArrayList<VariableDefinition>()),_localctx.stmts3);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(153);
				match(T__0);
				setState(154);
				((Func_definitionContext)_localctx).ID4 = match(ID);
				setState(155);
				match(T__2);
				setState(156);
				match(T__3);
				setState(157);
				match(T__4);
				setState(158);
				match(T__5);
				setState(159);
				match(T__6);
				setState(165);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__9) {
					{
					{
					{
					setState(160);
					((Func_definitionContext)_localctx).v4 = var_definitions();
					_localctx.stmts4.addAll(((Func_definitionContext)_localctx).v4.ast);
					}
					}
					}
					setState(167);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(173);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 131941420871688L) != 0)) {
					{
					{
					setState(168);
					((Func_definitionContext)_localctx).s4 = statements();
					_localctx.stmts4.addAll(((Func_definitionContext)_localctx).s4.ast);
					}
					}
					setState(175);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(176);
				match(T__7);
				((Func_definitionContext)_localctx).ast =  new FunctionDefinition(((Func_definitionContext)_localctx).ID4.getLine(), ((Func_definitionContext)_localctx).ID4.getCharPositionInLine()+1,
				                       (((Func_definitionContext)_localctx).ID4!=null?((Func_definitionContext)_localctx).ID4.getText():null), new FunctionType(VoidType.getInstance(), new ArrayList<VariableDefinition>()),_localctx.stmts4);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParamsContext extends ParserRuleContext {
		public List<VariableDefinition> ast = new ArrayList<VariableDefinition>();
		public Token ID1;
		public Type_simpleContext t1;
		public Token ID2;
		public Type_simpleContext t2;
		public List<TerminalNode> ID() { return getTokens(TSmmParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(TSmmParser.ID, i);
		}
		public List<Type_simpleContext> type_simple() {
			return getRuleContexts(Type_simpleContext.class);
		}
		public Type_simpleContext type_simple(int i) {
			return getRuleContext(Type_simpleContext.class,i);
		}
		public ParamsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_params; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterParams(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitParams(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitParams(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParamsContext params() throws RecognitionException {
		ParamsContext _localctx = new ParamsContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_params);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(180);
			((ParamsContext)_localctx).ID1 = match(ID);
			setState(181);
			match(T__4);
			setState(182);
			((ParamsContext)_localctx).t1 = type_simple();
			_localctx.ast.add(new VariableDefinition(((ParamsContext)_localctx).ID1.getLine(), ((ParamsContext)_localctx).ID1.getCharPositionInLine()+1, ((ParamsContext)_localctx).t1.ast, (((ParamsContext)_localctx).ID1!=null?((ParamsContext)_localctx).ID1.getText():null)));
			setState(193);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__8) {
				{
				{
				{
				setState(184);
				match(T__8);
				setState(185);
				((ParamsContext)_localctx).ID2 = match(ID);
				setState(186);
				match(T__4);
				setState(187);
				((ParamsContext)_localctx).t2 = type_simple();
				}
				_localctx.ast.add(new VariableDefinition(((ParamsContext)_localctx).ID2.getLine(), ((ParamsContext)_localctx).ID2.getCharPositionInLine()+1, ((ParamsContext)_localctx).t2.ast, (((ParamsContext)_localctx).ID2!=null?((ParamsContext)_localctx).ID2.getText():null)));
				}
				}
				setState(195);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Var_definitionsContext extends ParserRuleContext {
		public List<VariableDefinition> ast = new ArrayList<VariableDefinition>();
		public List<Variable> vars = new ArrayList<>();
		public Token ID1;
		public Token ID2;
		public TypeContext type;
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public List<TerminalNode> ID() { return getTokens(TSmmParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(TSmmParser.ID, i);
		}
		public Var_definitionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_var_definitions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterVar_definitions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitVar_definitions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitVar_definitions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Var_definitionsContext var_definitions() throws RecognitionException {
		Var_definitionsContext _localctx = new Var_definitionsContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_var_definitions);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(196);
			match(T__9);
			setState(197);
			((Var_definitionsContext)_localctx).ID1 = match(ID);
			_localctx.vars.add(new Variable(((Var_definitionsContext)_localctx).ID1.getLine(), ((Var_definitionsContext)_localctx).ID1.getCharPositionInLine()+1, (((Var_definitionsContext)_localctx).ID1!=null?((Var_definitionsContext)_localctx).ID1.getText():null)));
			setState(205);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__8) {
				{
				{
				{
				setState(199);
				match(T__8);
				setState(200);
				((Var_definitionsContext)_localctx).ID2 = match(ID);
				}
				_localctx.vars.add(
				new Variable(((Var_definitionsContext)_localctx).ID2.getLine(),((Var_definitionsContext)_localctx).ID2.getCharPositionInLine()+1, (((Var_definitionsContext)_localctx).ID2!=null?((Var_definitionsContext)_localctx).ID2.getText():null)));
				}
				}
				setState(207);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(208);
			match(T__4);
			setState(209);
			((Var_definitionsContext)_localctx).type = type();
			setState(210);
			match(T__10);
			_localctx.vars.forEach(var -> _localctx.ast.add(new VariableDefinition(var.getLine(), var.getColumn(), ((Var_definitionsContext)_localctx).type.ast,var.getName())));
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementsContext extends ParserRuleContext {
		public List<Statement> ast = new ArrayList<>();
		public List<Statement> stmts = new ArrayList<Statement>();
		public List<Statement> stmts2 = new ArrayList<Statement>();
		public List<Statement> stmts3 = new ArrayList<Statement>();
		public List<Statement> stmts4 = new ArrayList<Statement>();
		public List<Statement> stmts5 = new ArrayList<Statement>();
		public ExpressionContext expression;
		public StatementsContext statements;
		public BlockContext b1;
		public BlockContext b2;
		public ExpressionContext e1;
		public ExpressionContext e2;
		public Token ID;
		public ArgumentsContext arguments;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<StatementsContext> statements() {
			return getRuleContexts(StatementsContext.class);
		}
		public StatementsContext statements(int i) {
			return getRuleContext(StatementsContext.class,i);
		}
		public List<BlockContext> block() {
			return getRuleContexts(BlockContext.class);
		}
		public BlockContext block(int i) {
			return getRuleContext(BlockContext.class,i);
		}
		public TerminalNode ID() { return getToken(TSmmParser.ID, 0); }
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public StatementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statements; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterStatements(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitStatements(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitStatements(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementsContext statements() throws RecognitionException {
		StatementsContext _localctx = new StatementsContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_statements);
		int _la;
		try {
			setState(301);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(213);
				match(T__11);
				setState(214);
				match(T__2);
				setState(215);
				((StatementsContext)_localctx).expression = expression(0);
				setState(216);
				match(T__3);
				setState(217);
				match(T__6);
				setState(223);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 131941420871688L) != 0)) {
					{
					{
					setState(218);
					((StatementsContext)_localctx).statements = statements();
					_localctx.stmts.addAll(((StatementsContext)_localctx).statements.ast);
					}
					}
					setState(225);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(226);
				match(T__7);
				_localctx.ast.add(new While(((StatementsContext)_localctx).expression.ast.getLine(),
				            ((StatementsContext)_localctx).expression.ast.getColumn(), ((StatementsContext)_localctx).expression.ast, _localctx.stmts));
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(229);
				match(T__11);
				setState(230);
				match(T__2);
				setState(231);
				((StatementsContext)_localctx).expression = expression(0);
				setState(232);
				match(T__3);
				setState(233);
				((StatementsContext)_localctx).statements = statements();
				_localctx.stmts2.addAll(((StatementsContext)_localctx).statements.ast);
				_localctx.ast.add(new While(((StatementsContext)_localctx).expression.ast.getLine(),((StatementsContext)_localctx).expression.ast.getColumn(),
				            ((StatementsContext)_localctx).expression.ast, _localctx.stmts2));
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(237);
				match(T__12);
				setState(238);
				match(T__2);
				setState(239);
				((StatementsContext)_localctx).expression = expression(0);
				setState(240);
				match(T__3);
				setState(241);
				((StatementsContext)_localctx).b1 = block();
				setState(246);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
				case 1:
					{
					setState(242);
					match(T__13);
					setState(243);
					((StatementsContext)_localctx).b2 = block();
					((StatementsContext)_localctx).stmts3 =  ((StatementsContext)_localctx).b2.ast;
					}
					break;
				}
				_localctx.ast.add(new IfElse(((StatementsContext)_localctx).expression.ast.getLine(),
				            ((StatementsContext)_localctx).expression.ast.getColumn(), ((StatementsContext)_localctx).expression.ast, ((StatementsContext)_localctx).b1.ast, _localctx.stmts3));
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(250);
				match(T__14);
				setState(251);
				((StatementsContext)_localctx).e1 = expression(0);
				_localctx.ast.add(new Input(((StatementsContext)_localctx).e1.ast.getLine(), ((StatementsContext)_localctx).e1.ast.getColumn(), ((StatementsContext)_localctx).e1.ast));
				setState(259);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__8) {
					{
					{
					setState(253);
					match(T__8);
					setState(254);
					((StatementsContext)_localctx).e2 = expression(0);
					_localctx.ast.add(new Input(((StatementsContext)_localctx).e2.ast.getLine(), ((StatementsContext)_localctx).e2.ast.getColumn(), ((StatementsContext)_localctx).e2.ast));
					}
					}
					setState(261);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(262);
				match(T__10);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(264);
				match(T__15);
				setState(265);
				((StatementsContext)_localctx).e1 = expression(0);
				_localctx.ast.add(new Log(((StatementsContext)_localctx).e1.ast.getLine(), ((StatementsContext)_localctx).e1.ast.getColumn(), ((StatementsContext)_localctx).e1.ast));
				setState(273);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__8) {
					{
					{
					setState(267);
					match(T__8);
					setState(268);
					((StatementsContext)_localctx).e2 = expression(0);
					_localctx.ast.add(new Log(((StatementsContext)_localctx).e2.ast.getLine(), ((StatementsContext)_localctx).e2.ast.getColumn(), ((StatementsContext)_localctx).e2.ast));
					}
					}
					setState(275);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(276);
				match(T__10);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(278);
				((StatementsContext)_localctx).e1 = expression(0);
				setState(279);
				match(T__16);
				setState(280);
				((StatementsContext)_localctx).e2 = expression(0);
				setState(281);
				match(T__10);
				_localctx.ast.add(new Assignment(((StatementsContext)_localctx).e1.ast.getLine(), ((StatementsContext)_localctx).e2.ast.getColumn(), ((StatementsContext)_localctx).e1.ast, ((StatementsContext)_localctx).e2.ast));
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(284);
				((StatementsContext)_localctx).ID = match(ID);
				setState(285);
				match(T__2);
				setState(286);
				((StatementsContext)_localctx).arguments = arguments();
				setState(287);
				match(T__3);
				setState(288);
				match(T__10);
				_localctx.ast.add(new Invocation(((StatementsContext)_localctx).ID.getLine(), ((StatementsContext)_localctx).ID.getCharPositionInLine()+1,
				                                              new Variable(((StatementsContext)_localctx).ID.getLine(), ((StatementsContext)_localctx).ID.getCharPositionInLine()+1, (((StatementsContext)_localctx).ID!=null?((StatementsContext)_localctx).ID.getText():null)),((StatementsContext)_localctx).arguments.ast));
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(291);
				((StatementsContext)_localctx).ID = match(ID);
				setState(292);
				match(T__2);
				setState(293);
				match(T__3);
				setState(294);
				match(T__10);
				_localctx.ast.add(new Invocation(((StatementsContext)_localctx).ID.getLine(), ((StatementsContext)_localctx).ID.getCharPositionInLine()+1,
				                                                            new Variable(((StatementsContext)_localctx).ID.getLine(), ((StatementsContext)_localctx).ID.getCharPositionInLine()+1, (((StatementsContext)_localctx).ID!=null?((StatementsContext)_localctx).ID.getText():null)),new ArrayList<Expression>()));
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(296);
				match(T__17);
				setState(297);
				((StatementsContext)_localctx).expression = expression(0);
				setState(298);
				match(T__10);
				_localctx.ast.add(new Return(((StatementsContext)_localctx).expression.ast.getLine(), ((StatementsContext)_localctx).expression.ast.getColumn(),((StatementsContext)_localctx).expression.ast));
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public List<Statement> ast = new ArrayList<Statement>();
		public StatementsContext s1;
		public StatementsContext s2;
		public List<StatementsContext> statements() {
			return getRuleContexts(StatementsContext.class);
		}
		public StatementsContext statements(int i) {
			return getRuleContext(StatementsContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_block);
		int _la;
		try {
			setState(316);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__2:
			case T__11:
			case T__12:
			case T__14:
			case T__15:
			case T__17:
			case T__22:
			case T__23:
			case INT_CONSTANT:
			case REAL_CONSTANT:
			case CHAR_CONSTANT:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(303);
				((BlockContext)_localctx).s1 = statements();
				_localctx.ast.addAll(((BlockContext)_localctx).s1.ast);
				}
				break;
			case T__6:
				enterOuterAlt(_localctx, 2);
				{
				setState(306);
				match(T__6);
				setState(312);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 131941420871688L) != 0)) {
					{
					{
					setState(307);
					((BlockContext)_localctx).s2 = statements();
					_localctx.ast.addAll(((BlockContext)_localctx).s2.ast);
					}
					}
					setState(314);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(315);
				match(T__7);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public Expression ast;
		public List<Expression> exps = new ArrayList<>();
		public ExpressionContext e1;
		public ExpressionContext expression;
		public Token ID;
		public ArgumentsContext arguments;
		public Type_simpleContext type_simple;
		public Token INT_CONSTANT;
		public Token CHAR_CONSTANT;
		public Token REAL_CONSTANT;
		public Token OP;
		public ExpressionContext e2;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode ID() { return getToken(TSmmParser.ID, 0); }
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public Type_simpleContext type_simple() {
			return getRuleContext(Type_simpleContext.class,0);
		}
		public TerminalNode INT_CONSTANT() { return getToken(TSmmParser.INT_CONSTANT, 0); }
		public TerminalNode CHAR_CONSTANT() { return getToken(TSmmParser.CHAR_CONSTANT, 0); }
		public TerminalNode REAL_CONSTANT() { return getToken(TSmmParser.REAL_CONSTANT, 0); }
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 16;
		enterRecursionRule(_localctx, 16, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(357);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
			case 1:
				{
				setState(319);
				match(T__2);
				setState(320);
				((ExpressionContext)_localctx).expression = expression(0);
				setState(321);
				match(T__3);
				((ExpressionContext)_localctx).ast =  ((ExpressionContext)_localctx).expression.ast;
				}
				break;
			case 2:
				{
				setState(324);
				((ExpressionContext)_localctx).ID = match(ID);
				setState(325);
				match(T__2);
				setState(326);
				((ExpressionContext)_localctx).arguments = arguments();
				setState(327);
				match(T__3);
				((ExpressionContext)_localctx).ast =  new Invocation(((ExpressionContext)_localctx).ID.getLine(), ((ExpressionContext)_localctx).ID.getCharPositionInLine()+1,
				        new Variable(((ExpressionContext)_localctx).ID.getLine(), ((ExpressionContext)_localctx).ID.getCharPositionInLine()+1, (((ExpressionContext)_localctx).ID!=null?((ExpressionContext)_localctx).ID.getText():null)),((ExpressionContext)_localctx).arguments.ast);
				}
				break;
			case 3:
				{
				setState(330);
				((ExpressionContext)_localctx).ID = match(ID);
				setState(331);
				match(T__2);
				setState(332);
				match(T__3);
				((ExpressionContext)_localctx).ast =  new Invocation(((ExpressionContext)_localctx).ID.getLine(), ((ExpressionContext)_localctx).ID.getCharPositionInLine()+1,
				                new Variable(((ExpressionContext)_localctx).ID.getLine(), ((ExpressionContext)_localctx).ID.getCharPositionInLine()+1, (((ExpressionContext)_localctx).ID!=null?((ExpressionContext)_localctx).ID.getText():null)),new ArrayList<Expression>());
				}
				break;
			case 4:
				{
				setState(334);
				match(T__2);
				setState(335);
				((ExpressionContext)_localctx).expression = expression(0);
				setState(336);
				match(T__21);
				setState(337);
				((ExpressionContext)_localctx).type_simple = type_simple();
				setState(338);
				match(T__3);
				 ((ExpressionContext)_localctx).ast =  new Cast(((ExpressionContext)_localctx).expression.ast.getLine(), ((ExpressionContext)_localctx).expression.ast.getColumn(), ((ExpressionContext)_localctx).expression.ast, ((ExpressionContext)_localctx).type_simple.ast);
				}
				break;
			case 5:
				{
				setState(341);
				match(T__22);
				setState(342);
				((ExpressionContext)_localctx).expression = expression(10);
				((ExpressionContext)_localctx).ast =  new UnaryMinus(((ExpressionContext)_localctx).expression.ast.getLine(), ((ExpressionContext)_localctx).expression.ast.getColumn(), ((ExpressionContext)_localctx).expression.ast);
				}
				break;
			case 6:
				{
				setState(345);
				match(T__23);
				setState(346);
				((ExpressionContext)_localctx).expression = expression(9);
				((ExpressionContext)_localctx).ast =  new UnaryNot(((ExpressionContext)_localctx).expression.ast.getLine(), ((ExpressionContext)_localctx).expression.ast.getColumn(), ((ExpressionContext)_localctx).expression.ast);
				}
				break;
			case 7:
				{
				setState(349);
				((ExpressionContext)_localctx).INT_CONSTANT = match(INT_CONSTANT);
				 ((ExpressionContext)_localctx).ast =  new IntLiteral(((ExpressionContext)_localctx).INT_CONSTANT.getLine(), ((ExpressionContext)_localctx).INT_CONSTANT.getCharPositionInLine()+1,
				        LexerHelper.lexemeToInt((((ExpressionContext)_localctx).INT_CONSTANT!=null?((ExpressionContext)_localctx).INT_CONSTANT.getText():null))); 
				}
				break;
			case 8:
				{
				setState(351);
				((ExpressionContext)_localctx).CHAR_CONSTANT = match(CHAR_CONSTANT);
				 ((ExpressionContext)_localctx).ast =  new CharLiteral(((ExpressionContext)_localctx).CHAR_CONSTANT.getLine(), ((ExpressionContext)_localctx).CHAR_CONSTANT.getCharPositionInLine()+1,
				        LexerHelper.lexemeToChar((((ExpressionContext)_localctx).CHAR_CONSTANT!=null?((ExpressionContext)_localctx).CHAR_CONSTANT.getText():null)));
				}
				break;
			case 9:
				{
				setState(353);
				((ExpressionContext)_localctx).REAL_CONSTANT = match(REAL_CONSTANT);
				 ((ExpressionContext)_localctx).ast =  new NumberLiteral(((ExpressionContext)_localctx).REAL_CONSTANT.getLine(), ((ExpressionContext)_localctx).REAL_CONSTANT.getCharPositionInLine()+1,
				         LexerHelper.lexemeToReal((((ExpressionContext)_localctx).REAL_CONSTANT!=null?((ExpressionContext)_localctx).REAL_CONSTANT.getText():null)));
				}
				break;
			case 10:
				{
				setState(355);
				((ExpressionContext)_localctx).ID = match(ID);
				 ((ExpressionContext)_localctx).ast =  new Variable(((ExpressionContext)_localctx).ID.getLine(), ((ExpressionContext)_localctx).ID.getCharPositionInLine()+1, (((ExpressionContext)_localctx).ID!=null?((ExpressionContext)_localctx).ID.getText():null));
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(391);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(389);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,23,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(359);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(360);
						((ExpressionContext)_localctx).OP = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 234881024L) != 0)) ) {
							((ExpressionContext)_localctx).OP = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(361);
						((ExpressionContext)_localctx).e2 = ((ExpressionContext)_localctx).expression = expression(9);
						 ((ExpressionContext)_localctx).ast =  new Arithmetic(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), (((ExpressionContext)_localctx).OP!=null?((ExpressionContext)_localctx).OP.getText():null) ,((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast);
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(364);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(365);
						((ExpressionContext)_localctx).OP = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__22 || _la==T__27) ) {
							((ExpressionContext)_localctx).OP = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(366);
						((ExpressionContext)_localctx).e2 = ((ExpressionContext)_localctx).expression = expression(8);
						 ((ExpressionContext)_localctx).ast =  new Arithmetic(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), (((ExpressionContext)_localctx).OP!=null?((ExpressionContext)_localctx).OP.getText():null),((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast);
						}
						break;
					case 3:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(369);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(370);
						((ExpressionContext)_localctx).OP = _input.LT(1);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 33822867456L) != 0)) ) {
							((ExpressionContext)_localctx).OP = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(371);
						((ExpressionContext)_localctx).e2 = ((ExpressionContext)_localctx).expression = expression(7);
						((ExpressionContext)_localctx).ast =  new Comparative(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), (((ExpressionContext)_localctx).OP!=null?((ExpressionContext)_localctx).OP.getText():null),
						                  ((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast);
						}
						break;
					case 4:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(374);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(375);
						((ExpressionContext)_localctx).OP = _input.LT(1);
						_la = _input.LA(1);
						if ( !(_la==T__34 || _la==T__35) ) {
							((ExpressionContext)_localctx).OP = (Token)_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(376);
						((ExpressionContext)_localctx).e2 = ((ExpressionContext)_localctx).expression = expression(6);
						((ExpressionContext)_localctx).ast =  new Logical(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), (((ExpressionContext)_localctx).OP!=null?((ExpressionContext)_localctx).OP.getText():null), ((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast);
						}
						break;
					case 5:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(379);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(380);
						match(T__18);
						setState(381);
						((ExpressionContext)_localctx).e2 = ((ExpressionContext)_localctx).expression = expression(0);
						setState(382);
						match(T__19);
						 ((ExpressionContext)_localctx).ast =  new ArrayAccess(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, ((ExpressionContext)_localctx).e2.ast);
						}
						break;
					case 6:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						_localctx.e1 = _prevctx;
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(385);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(386);
						match(T__20);
						setState(387);
						((ExpressionContext)_localctx).ID = match(ID);
						 ((ExpressionContext)_localctx).ast =  new FieldAccess(((ExpressionContext)_localctx).e1.ast.getLine(), ((ExpressionContext)_localctx).e1.ast.getColumn(), ((ExpressionContext)_localctx).e1.ast, (((ExpressionContext)_localctx).ID!=null?((ExpressionContext)_localctx).ID.getText():null));
						}
						break;
					}
					} 
				}
				setState(393);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,24,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentsContext extends ParserRuleContext {
		public List<Expression> ast = new ArrayList<Expression>();
		public ExpressionContext e1;
		public ExpressionContext e2;
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public ArgumentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arguments; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterArguments(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitArguments(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitArguments(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentsContext arguments() throws RecognitionException {
		ArgumentsContext _localctx = new ArgumentsContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_arguments);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(394);
			((ArgumentsContext)_localctx).e1 = expression(0);
			_localctx.ast.add(((ArgumentsContext)_localctx).e1.ast);
			setState(402);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__8) {
				{
				{
				setState(396);
				match(T__8);
				setState(397);
				((ArgumentsContext)_localctx).e2 = expression(0);
				_localctx.ast.add(((ArgumentsContext)_localctx).e2.ast);
				}
				}
				setState(404);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeContext extends ParserRuleContext {
		public Type ast;
		public List<RecordField> fields = new ArrayList<RecordField>();;
		public Token INT_CONSTANT;
		public TypeContext type;
		public Record_fieldsContext record_fields;
		public TerminalNode INT_CONSTANT() { return getToken(TSmmParser.INT_CONSTANT, 0); }
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public List<Record_fieldsContext> record_fields() {
			return getRuleContexts(Record_fieldsContext.class);
		}
		public Record_fieldsContext record_fields(int i) {
			return getRuleContext(Record_fieldsContext.class,i);
		}
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_type);
		int _la;
		try {
			setState(428);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,27,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(405);
				match(T__36);
				 ((TypeContext)_localctx).ast =  IntType.getInstance();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(407);
				match(T__37);
				 ((TypeContext)_localctx).ast =  CharType.getInstance();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(409);
				match(T__38);
				 ((TypeContext)_localctx).ast =  NumberType.getInstance();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(411);
				match(T__18);
				setState(412);
				((TypeContext)_localctx).INT_CONSTANT = match(INT_CONSTANT);
				setState(413);
				match(T__19);
				setState(414);
				((TypeContext)_localctx).type = type();
				 ((TypeContext)_localctx).ast =  new ArrayType(LexerHelper.lexemeToInt((((TypeContext)_localctx).INT_CONSTANT!=null?((TypeContext)_localctx).INT_CONSTANT.getText():null)), ((TypeContext)_localctx).type.ast);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(417);
				match(T__18);
				setState(423);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==T__9) {
					{
					{
					setState(418);
					((TypeContext)_localctx).record_fields = record_fields();
					_localctx.fields.addAll(((TypeContext)_localctx).record_fields.ast);
					}
					}
					setState(425);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(426);
				match(T__19);
				((TypeContext)_localctx).ast =  new RecordType(_localctx.fields);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Record_fieldsContext extends ParserRuleContext {
		public List<RecordField> ast = new ArrayList<>();
		public List<Variable> vars = new ArrayList<>();
		public Token ID1;
		public Token ID2;
		public TypeContext type;
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public List<TerminalNode> ID() { return getTokens(TSmmParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(TSmmParser.ID, i);
		}
		public Record_fieldsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_record_fields; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterRecord_fields(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitRecord_fields(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitRecord_fields(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Record_fieldsContext record_fields() throws RecognitionException {
		Record_fieldsContext _localctx = new Record_fieldsContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_record_fields);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(430);
			match(T__9);
			setState(431);
			((Record_fieldsContext)_localctx).ID1 = match(ID);
			_localctx.vars.add(new Variable(((Record_fieldsContext)_localctx).ID1.getLine(), ((Record_fieldsContext)_localctx).ID1.getCharPositionInLine()+1, (((Record_fieldsContext)_localctx).ID1!=null?((Record_fieldsContext)_localctx).ID1.getText():null)));
			setState(438);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==T__8) {
				{
				{
				setState(433);
				match(T__8);
				setState(434);
				((Record_fieldsContext)_localctx).ID2 = match(ID);
				_localctx.vars.add(new Variable(((Record_fieldsContext)_localctx).ID2.getLine(),((Record_fieldsContext)_localctx).ID2.getCharPositionInLine()+1, (((Record_fieldsContext)_localctx).ID2!=null?((Record_fieldsContext)_localctx).ID2.getText():null)));
				}
				}
				setState(440);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(441);
			match(T__4);
			setState(442);
			((Record_fieldsContext)_localctx).type = type();
			setState(443);
			match(T__10);
			_localctx.vars.forEach(var -> _localctx.ast.add(new RecordField(var.getLine(), var.getColumn(),var.getName(),((Record_fieldsContext)_localctx).type.ast)));
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_simpleContext extends ParserRuleContext {
		public Type ast;
		public Type_simpleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_simple; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).enterType_simple(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TSmmListener ) ((TSmmListener)listener).exitType_simple(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TSmmVisitor ) return ((TSmmVisitor<? extends T>)visitor).visitType_simple(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_simpleContext type_simple() throws RecognitionException {
		Type_simpleContext _localctx = new Type_simpleContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_type_simple);
		try {
			setState(452);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__36:
				enterOuterAlt(_localctx, 1);
				{
				setState(446);
				match(T__36);
				 ((Type_simpleContext)_localctx).ast =  IntType.getInstance();
				}
				break;
			case T__37:
				enterOuterAlt(_localctx, 2);
				{
				setState(448);
				match(T__37);
				 ((Type_simpleContext)_localctx).ast =  CharType.getInstance();
				}
				break;
			case T__38:
				enterOuterAlt(_localctx, 3);
				{
				setState(450);
				match(T__38);
				 ((Type_simpleContext)_localctx).ast =  NumberType.getInstance();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 8:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 8);
		case 1:
			return precpred(_ctx, 7);
		case 2:
			return precpred(_ctx, 6);
		case 3:
			return precpred(_ctx, 5);
		case 4:
			return precpred(_ctx, 13);
		case 5:
			return precpred(_ctx, 12);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001.\u01c7\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000\u001e\b\u0000"+
		"\n\u0000\f\u0000!\t\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001"+
		"2\b\u0001\n\u0001\f\u00015\t\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0005\u0001:\b\u0001\n\u0001\f\u0001=\t\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0003\u0002H\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0005\u0003U\b\u0003\n\u0003\f\u0003X\t\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003]\b\u0003\n\u0003\f\u0003"+
		"`\t\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003p\b\u0003\n\u0003\f\u0003"+
		"s\t\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003x\b\u0003\n\u0003"+
		"\f\u0003{\t\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0005\u0003\u008a\b\u0003\n\u0003\f\u0003"+
		"\u008d\t\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003\u0092\b"+
		"\u0003\n\u0003\f\u0003\u0095\t\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003\u00a4\b\u0003"+
		"\n\u0003\f\u0003\u00a7\t\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005"+
		"\u0003\u00ac\b\u0003\n\u0003\f\u0003\u00af\t\u0003\u0001\u0003\u0001\u0003"+
		"\u0003\u0003\u00b3\b\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0005\u0004\u00c0\b\u0004\n\u0004\f\u0004\u00c3\t\u0004\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0005\u0005\u00cc\b\u0005\n\u0005\f\u0005\u00cf\t\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0005\u0006\u00de\b\u0006\n\u0006\f\u0006\u00e1\t\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006\u00f7\b\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005"+
		"\u0006\u0102\b\u0006\n\u0006\f\u0006\u0105\t\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0005\u0006\u0110\b\u0006\n\u0006\f\u0006\u0113\t\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006\u012e\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007\u0137\b\u0007\n"+
		"\u0007\f\u0007\u013a\t\u0007\u0001\u0007\u0003\u0007\u013d\b\u0007\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0003\b\u0166\b\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0005\b\u0186"+
		"\b\b\n\b\f\b\u0189\t\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t"+
		"\u0005\t\u0191\b\t\n\t\f\t\u0194\t\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0005\n\u01a6\b\n\n\n\f\n\u01a9\t\n\u0001\n\u0001\n"+
		"\u0003\n\u01ad\b\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0005\u000b\u01b5\b\u000b\n\u000b\f\u000b\u01b8\t\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u01c5\b\f\u0001\f\u0000\u0001"+
		"\u0010\r\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018"+
		"\u0000\u0004\u0001\u0000\u0019\u001b\u0002\u0000\u0017\u0017\u001c\u001c"+
		"\u0001\u0000\u001d\"\u0001\u0000#$\u01f0\u0000\u001f\u0001\u0000\u0000"+
		"\u0000\u0002\'\u0001\u0000\u0000\u0000\u0004G\u0001\u0000\u0000\u0000"+
		"\u0006\u00b2\u0001\u0000\u0000\u0000\b\u00b4\u0001\u0000\u0000\u0000\n"+
		"\u00c4\u0001\u0000\u0000\u0000\f\u012d\u0001\u0000\u0000\u0000\u000e\u013c"+
		"\u0001\u0000\u0000\u0000\u0010\u0165\u0001\u0000\u0000\u0000\u0012\u018a"+
		"\u0001\u0000\u0000\u0000\u0014\u01ac\u0001\u0000\u0000\u0000\u0016\u01ae"+
		"\u0001\u0000\u0000\u0000\u0018\u01c4\u0001\u0000\u0000\u0000\u001a\u001b"+
		"\u0003\u0004\u0002\u0000\u001b\u001c\u0006\u0000\uffff\uffff\u0000\u001c"+
		"\u001e\u0001\u0000\u0000\u0000\u001d\u001a\u0001\u0000\u0000\u0000\u001e"+
		"!\u0001\u0000\u0000\u0000\u001f\u001d\u0001\u0000\u0000\u0000\u001f \u0001"+
		"\u0000\u0000\u0000 \"\u0001\u0000\u0000\u0000!\u001f\u0001\u0000\u0000"+
		"\u0000\"#\u0003\u0002\u0001\u0000#$\u0006\u0000\uffff\uffff\u0000$%\u0006"+
		"\u0000\uffff\uffff\u0000%&\u0005\u0000\u0000\u0001&\u0001\u0001\u0000"+
		"\u0000\u0000\'(\u0005\u0001\u0000\u0000()\u0005\u0002\u0000\u0000)*\u0005"+
		"\u0003\u0000\u0000*+\u0005\u0004\u0000\u0000+,\u0005\u0005\u0000\u0000"+
		",-\u0005\u0006\u0000\u0000-3\u0005\u0007\u0000\u0000./\u0003\n\u0005\u0000"+
		"/0\u0006\u0001\uffff\uffff\u000002\u0001\u0000\u0000\u00001.\u0001\u0000"+
		"\u0000\u000025\u0001\u0000\u0000\u000031\u0001\u0000\u0000\u000034\u0001"+
		"\u0000\u0000\u00004;\u0001\u0000\u0000\u000053\u0001\u0000\u0000\u0000"+
		"67\u0003\f\u0006\u000078\u0006\u0001\uffff\uffff\u00008:\u0001\u0000\u0000"+
		"\u000096\u0001\u0000\u0000\u0000:=\u0001\u0000\u0000\u0000;9\u0001\u0000"+
		"\u0000\u0000;<\u0001\u0000\u0000\u0000<>\u0001\u0000\u0000\u0000=;\u0001"+
		"\u0000\u0000\u0000>?\u0005\b\u0000\u0000?@\u0006\u0001\uffff\uffff\u0000"+
		"@\u0003\u0001\u0000\u0000\u0000AB\u0003\n\u0005\u0000BC\u0006\u0002\uffff"+
		"\uffff\u0000CH\u0001\u0000\u0000\u0000DE\u0003\u0006\u0003\u0000EF\u0006"+
		"\u0002\uffff\uffff\u0000FH\u0001\u0000\u0000\u0000GA\u0001\u0000\u0000"+
		"\u0000GD\u0001\u0000\u0000\u0000H\u0005\u0001\u0000\u0000\u0000IJ\u0005"+
		"\u0001\u0000\u0000JK\u0005.\u0000\u0000KL\u0005\u0003\u0000\u0000LM\u0003"+
		"\b\u0004\u0000MN\u0005\u0004\u0000\u0000NO\u0005\u0005\u0000\u0000OP\u0003"+
		"\u0018\f\u0000PV\u0005\u0007\u0000\u0000QR\u0003\n\u0005\u0000RS\u0006"+
		"\u0003\uffff\uffff\u0000SU\u0001\u0000\u0000\u0000TQ\u0001\u0000\u0000"+
		"\u0000UX\u0001\u0000\u0000\u0000VT\u0001\u0000\u0000\u0000VW\u0001\u0000"+
		"\u0000\u0000W^\u0001\u0000\u0000\u0000XV\u0001\u0000\u0000\u0000YZ\u0003"+
		"\f\u0006\u0000Z[\u0006\u0003\uffff\uffff\u0000[]\u0001\u0000\u0000\u0000"+
		"\\Y\u0001\u0000\u0000\u0000]`\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000"+
		"\u0000^_\u0001\u0000\u0000\u0000_a\u0001\u0000\u0000\u0000`^\u0001\u0000"+
		"\u0000\u0000ab\u0005\b\u0000\u0000bc\u0006\u0003\uffff\uffff\u0000c\u00b3"+
		"\u0001\u0000\u0000\u0000de\u0005\u0001\u0000\u0000ef\u0005.\u0000\u0000"+
		"fg\u0005\u0003\u0000\u0000gh\u0003\b\u0004\u0000hi\u0005\u0004\u0000\u0000"+
		"ij\u0005\u0005\u0000\u0000jk\u0005\u0006\u0000\u0000kq\u0005\u0007\u0000"+
		"\u0000lm\u0003\n\u0005\u0000mn\u0006\u0003\uffff\uffff\u0000np\u0001\u0000"+
		"\u0000\u0000ol\u0001\u0000\u0000\u0000ps\u0001\u0000\u0000\u0000qo\u0001"+
		"\u0000\u0000\u0000qr\u0001\u0000\u0000\u0000ry\u0001\u0000\u0000\u0000"+
		"sq\u0001\u0000\u0000\u0000tu\u0003\f\u0006\u0000uv\u0006\u0003\uffff\uffff"+
		"\u0000vx\u0001\u0000\u0000\u0000wt\u0001\u0000\u0000\u0000x{\u0001\u0000"+
		"\u0000\u0000yw\u0001\u0000\u0000\u0000yz\u0001\u0000\u0000\u0000z|\u0001"+
		"\u0000\u0000\u0000{y\u0001\u0000\u0000\u0000|}\u0005\b\u0000\u0000}~\u0006"+
		"\u0003\uffff\uffff\u0000~\u00b3\u0001\u0000\u0000\u0000\u007f\u0080\u0005"+
		"\u0001\u0000\u0000\u0080\u0081\u0005.\u0000\u0000\u0081\u0082\u0005\u0003"+
		"\u0000\u0000\u0082\u0083\u0005\u0004\u0000\u0000\u0083\u0084\u0005\u0005"+
		"\u0000\u0000\u0084\u0085\u0003\u0018\f\u0000\u0085\u008b\u0005\u0007\u0000"+
		"\u0000\u0086\u0087\u0003\n\u0005\u0000\u0087\u0088\u0006\u0003\uffff\uffff"+
		"\u0000\u0088\u008a\u0001\u0000\u0000\u0000\u0089\u0086\u0001\u0000\u0000"+
		"\u0000\u008a\u008d\u0001\u0000\u0000\u0000\u008b\u0089\u0001\u0000\u0000"+
		"\u0000\u008b\u008c\u0001\u0000\u0000\u0000\u008c\u0093\u0001\u0000\u0000"+
		"\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008e\u008f\u0003\f\u0006\u0000"+
		"\u008f\u0090\u0006\u0003\uffff\uffff\u0000\u0090\u0092\u0001\u0000\u0000"+
		"\u0000\u0091\u008e\u0001\u0000\u0000\u0000\u0092\u0095\u0001\u0000\u0000"+
		"\u0000\u0093\u0091\u0001\u0000\u0000\u0000\u0093\u0094\u0001\u0000\u0000"+
		"\u0000\u0094\u0096\u0001\u0000\u0000\u0000\u0095\u0093\u0001\u0000\u0000"+
		"\u0000\u0096\u0097\u0005\b\u0000\u0000\u0097\u0098\u0006\u0003\uffff\uffff"+
		"\u0000\u0098\u00b3\u0001\u0000\u0000\u0000\u0099\u009a\u0005\u0001\u0000"+
		"\u0000\u009a\u009b\u0005.\u0000\u0000\u009b\u009c\u0005\u0003\u0000\u0000"+
		"\u009c\u009d\u0005\u0004\u0000\u0000\u009d\u009e\u0005\u0005\u0000\u0000"+
		"\u009e\u009f\u0005\u0006\u0000\u0000\u009f\u00a5\u0005\u0007\u0000\u0000"+
		"\u00a0\u00a1\u0003\n\u0005\u0000\u00a1\u00a2\u0006\u0003\uffff\uffff\u0000"+
		"\u00a2\u00a4\u0001\u0000\u0000\u0000\u00a3\u00a0\u0001\u0000\u0000\u0000"+
		"\u00a4\u00a7\u0001\u0000\u0000\u0000\u00a5\u00a3\u0001\u0000\u0000\u0000"+
		"\u00a5\u00a6\u0001\u0000\u0000\u0000\u00a6\u00ad\u0001\u0000\u0000\u0000"+
		"\u00a7\u00a5\u0001\u0000\u0000\u0000\u00a8\u00a9\u0003\f\u0006\u0000\u00a9"+
		"\u00aa\u0006\u0003\uffff\uffff\u0000\u00aa\u00ac\u0001\u0000\u0000\u0000"+
		"\u00ab\u00a8\u0001\u0000\u0000\u0000\u00ac\u00af\u0001\u0000\u0000\u0000"+
		"\u00ad\u00ab\u0001\u0000\u0000\u0000\u00ad\u00ae\u0001\u0000\u0000\u0000"+
		"\u00ae\u00b0\u0001\u0000\u0000\u0000\u00af\u00ad\u0001\u0000\u0000\u0000"+
		"\u00b0\u00b1\u0005\b\u0000\u0000\u00b1\u00b3\u0006\u0003\uffff\uffff\u0000"+
		"\u00b2I\u0001\u0000\u0000\u0000\u00b2d\u0001\u0000\u0000\u0000\u00b2\u007f"+
		"\u0001\u0000\u0000\u0000\u00b2\u0099\u0001\u0000\u0000\u0000\u00b3\u0007"+
		"\u0001\u0000\u0000\u0000\u00b4\u00b5\u0005.\u0000\u0000\u00b5\u00b6\u0005"+
		"\u0005\u0000\u0000\u00b6\u00b7\u0003\u0018\f\u0000\u00b7\u00c1\u0006\u0004"+
		"\uffff\uffff\u0000\u00b8\u00b9\u0005\t\u0000\u0000\u00b9\u00ba\u0005."+
		"\u0000\u0000\u00ba\u00bb\u0005\u0005\u0000\u0000\u00bb\u00bc\u0003\u0018"+
		"\f\u0000\u00bc\u00bd\u0001\u0000\u0000\u0000\u00bd\u00be\u0006\u0004\uffff"+
		"\uffff\u0000\u00be\u00c0\u0001\u0000\u0000\u0000\u00bf\u00b8\u0001\u0000"+
		"\u0000\u0000\u00c0\u00c3\u0001\u0000\u0000\u0000\u00c1\u00bf\u0001\u0000"+
		"\u0000\u0000\u00c1\u00c2\u0001\u0000\u0000\u0000\u00c2\t\u0001\u0000\u0000"+
		"\u0000\u00c3\u00c1\u0001\u0000\u0000\u0000\u00c4\u00c5\u0005\n\u0000\u0000"+
		"\u00c5\u00c6\u0005.\u0000\u0000\u00c6\u00cd\u0006\u0005\uffff\uffff\u0000"+
		"\u00c7\u00c8\u0005\t\u0000\u0000\u00c8\u00c9\u0005.\u0000\u0000\u00c9"+
		"\u00ca\u0001\u0000\u0000\u0000\u00ca\u00cc\u0006\u0005\uffff\uffff\u0000"+
		"\u00cb\u00c7\u0001\u0000\u0000\u0000\u00cc\u00cf\u0001\u0000\u0000\u0000"+
		"\u00cd\u00cb\u0001\u0000\u0000\u0000\u00cd\u00ce\u0001\u0000\u0000\u0000"+
		"\u00ce\u00d0\u0001\u0000\u0000\u0000\u00cf\u00cd\u0001\u0000\u0000\u0000"+
		"\u00d0\u00d1\u0005\u0005\u0000\u0000\u00d1\u00d2\u0003\u0014\n\u0000\u00d2"+
		"\u00d3\u0005\u000b\u0000\u0000\u00d3\u00d4\u0006\u0005\uffff\uffff\u0000"+
		"\u00d4\u000b\u0001\u0000\u0000\u0000\u00d5\u00d6\u0005\f\u0000\u0000\u00d6"+
		"\u00d7\u0005\u0003\u0000\u0000\u00d7\u00d8\u0003\u0010\b\u0000\u00d8\u00d9"+
		"\u0005\u0004\u0000\u0000\u00d9\u00df\u0005\u0007\u0000\u0000\u00da\u00db"+
		"\u0003\f\u0006\u0000\u00db\u00dc\u0006\u0006\uffff\uffff\u0000\u00dc\u00de"+
		"\u0001\u0000\u0000\u0000\u00dd\u00da\u0001\u0000\u0000\u0000\u00de\u00e1"+
		"\u0001\u0000\u0000\u0000\u00df\u00dd\u0001\u0000\u0000\u0000\u00df\u00e0"+
		"\u0001\u0000\u0000\u0000\u00e0\u00e2\u0001\u0000\u0000\u0000\u00e1\u00df"+
		"\u0001\u0000\u0000\u0000\u00e2\u00e3\u0005\b\u0000\u0000\u00e3\u00e4\u0006"+
		"\u0006\uffff\uffff\u0000\u00e4\u012e\u0001\u0000\u0000\u0000\u00e5\u00e6"+
		"\u0005\f\u0000\u0000\u00e6\u00e7\u0005\u0003\u0000\u0000\u00e7\u00e8\u0003"+
		"\u0010\b\u0000\u00e8\u00e9\u0005\u0004\u0000\u0000\u00e9\u00ea\u0003\f"+
		"\u0006\u0000\u00ea\u00eb\u0006\u0006\uffff\uffff\u0000\u00eb\u00ec\u0006"+
		"\u0006\uffff\uffff\u0000\u00ec\u012e\u0001\u0000\u0000\u0000\u00ed\u00ee"+
		"\u0005\r\u0000\u0000\u00ee\u00ef\u0005\u0003\u0000\u0000\u00ef\u00f0\u0003"+
		"\u0010\b\u0000\u00f0\u00f1\u0005\u0004\u0000\u0000\u00f1\u00f6\u0003\u000e"+
		"\u0007\u0000\u00f2\u00f3\u0005\u000e\u0000\u0000\u00f3\u00f4\u0003\u000e"+
		"\u0007\u0000\u00f4\u00f5\u0006\u0006\uffff\uffff\u0000\u00f5\u00f7\u0001"+
		"\u0000\u0000\u0000\u00f6\u00f2\u0001\u0000\u0000\u0000\u00f6\u00f7\u0001"+
		"\u0000\u0000\u0000\u00f7\u00f8\u0001\u0000\u0000\u0000\u00f8\u00f9\u0006"+
		"\u0006\uffff\uffff\u0000\u00f9\u012e\u0001\u0000\u0000\u0000\u00fa\u00fb"+
		"\u0005\u000f\u0000\u0000\u00fb\u00fc\u0003\u0010\b\u0000\u00fc\u0103\u0006"+
		"\u0006\uffff\uffff\u0000\u00fd\u00fe\u0005\t\u0000\u0000\u00fe\u00ff\u0003"+
		"\u0010\b\u0000\u00ff\u0100\u0006\u0006\uffff\uffff\u0000\u0100\u0102\u0001"+
		"\u0000\u0000\u0000\u0101\u00fd\u0001\u0000\u0000\u0000\u0102\u0105\u0001"+
		"\u0000\u0000\u0000\u0103\u0101\u0001\u0000\u0000\u0000\u0103\u0104\u0001"+
		"\u0000\u0000\u0000\u0104\u0106\u0001\u0000\u0000\u0000\u0105\u0103\u0001"+
		"\u0000\u0000\u0000\u0106\u0107\u0005\u000b\u0000\u0000\u0107\u012e\u0001"+
		"\u0000\u0000\u0000\u0108\u0109\u0005\u0010\u0000\u0000\u0109\u010a\u0003"+
		"\u0010\b\u0000\u010a\u0111\u0006\u0006\uffff\uffff\u0000\u010b\u010c\u0005"+
		"\t\u0000\u0000\u010c\u010d\u0003\u0010\b\u0000\u010d\u010e\u0006\u0006"+
		"\uffff\uffff\u0000\u010e\u0110\u0001\u0000\u0000\u0000\u010f\u010b\u0001"+
		"\u0000\u0000\u0000\u0110\u0113\u0001\u0000\u0000\u0000\u0111\u010f\u0001"+
		"\u0000\u0000\u0000\u0111\u0112\u0001\u0000\u0000\u0000\u0112\u0114\u0001"+
		"\u0000\u0000\u0000\u0113\u0111\u0001\u0000\u0000\u0000\u0114\u0115\u0005"+
		"\u000b\u0000\u0000\u0115\u012e\u0001\u0000\u0000\u0000\u0116\u0117\u0003"+
		"\u0010\b\u0000\u0117\u0118\u0005\u0011\u0000\u0000\u0118\u0119\u0003\u0010"+
		"\b\u0000\u0119\u011a\u0005\u000b\u0000\u0000\u011a\u011b\u0006\u0006\uffff"+
		"\uffff\u0000\u011b\u012e\u0001\u0000\u0000\u0000\u011c\u011d\u0005.\u0000"+
		"\u0000\u011d\u011e\u0005\u0003\u0000\u0000\u011e\u011f\u0003\u0012\t\u0000"+
		"\u011f\u0120\u0005\u0004\u0000\u0000\u0120\u0121\u0005\u000b\u0000\u0000"+
		"\u0121\u0122\u0006\u0006\uffff\uffff\u0000\u0122\u012e\u0001\u0000\u0000"+
		"\u0000\u0123\u0124\u0005.\u0000\u0000\u0124\u0125\u0005\u0003\u0000\u0000"+
		"\u0125\u0126\u0005\u0004\u0000\u0000\u0126\u0127\u0005\u000b\u0000\u0000"+
		"\u0127\u012e\u0006\u0006\uffff\uffff\u0000\u0128\u0129\u0005\u0012\u0000"+
		"\u0000\u0129\u012a\u0003\u0010\b\u0000\u012a\u012b\u0005\u000b\u0000\u0000"+
		"\u012b\u012c\u0006\u0006\uffff\uffff\u0000\u012c\u012e\u0001\u0000\u0000"+
		"\u0000\u012d\u00d5\u0001\u0000\u0000\u0000\u012d\u00e5\u0001\u0000\u0000"+
		"\u0000\u012d\u00ed\u0001\u0000\u0000\u0000\u012d\u00fa\u0001\u0000\u0000"+
		"\u0000\u012d\u0108\u0001\u0000\u0000\u0000\u012d\u0116\u0001\u0000\u0000"+
		"\u0000\u012d\u011c\u0001\u0000\u0000\u0000\u012d\u0123\u0001\u0000\u0000"+
		"\u0000\u012d\u0128\u0001\u0000\u0000\u0000\u012e\r\u0001\u0000\u0000\u0000"+
		"\u012f\u0130\u0003\f\u0006\u0000\u0130\u0131\u0006\u0007\uffff\uffff\u0000"+
		"\u0131\u013d\u0001\u0000\u0000\u0000\u0132\u0138\u0005\u0007\u0000\u0000"+
		"\u0133\u0134\u0003\f\u0006\u0000\u0134\u0135\u0006\u0007\uffff\uffff\u0000"+
		"\u0135\u0137\u0001\u0000\u0000\u0000\u0136\u0133\u0001\u0000\u0000\u0000"+
		"\u0137\u013a\u0001\u0000\u0000\u0000\u0138\u0136\u0001\u0000\u0000\u0000"+
		"\u0138\u0139\u0001\u0000\u0000\u0000\u0139\u013b\u0001\u0000\u0000\u0000"+
		"\u013a\u0138\u0001\u0000\u0000\u0000\u013b\u013d\u0005\b\u0000\u0000\u013c"+
		"\u012f\u0001\u0000\u0000\u0000\u013c\u0132\u0001\u0000\u0000\u0000\u013d"+
		"\u000f\u0001\u0000\u0000\u0000\u013e\u013f\u0006\b\uffff\uffff\u0000\u013f"+
		"\u0140\u0005\u0003\u0000\u0000\u0140\u0141\u0003\u0010\b\u0000\u0141\u0142"+
		"\u0005\u0004\u0000\u0000\u0142\u0143\u0006\b\uffff\uffff\u0000\u0143\u0166"+
		"\u0001\u0000\u0000\u0000\u0144\u0145\u0005.\u0000\u0000\u0145\u0146\u0005"+
		"\u0003\u0000\u0000\u0146\u0147\u0003\u0012\t\u0000\u0147\u0148\u0005\u0004"+
		"\u0000\u0000\u0148\u0149\u0006\b\uffff\uffff\u0000\u0149\u0166\u0001\u0000"+
		"\u0000\u0000\u014a\u014b\u0005.\u0000\u0000\u014b\u014c\u0005\u0003\u0000"+
		"\u0000\u014c\u014d\u0005\u0004\u0000\u0000\u014d\u0166\u0006\b\uffff\uffff"+
		"\u0000\u014e\u014f\u0005\u0003\u0000\u0000\u014f\u0150\u0003\u0010\b\u0000"+
		"\u0150\u0151\u0005\u0016\u0000\u0000\u0151\u0152\u0003\u0018\f\u0000\u0152"+
		"\u0153\u0005\u0004\u0000\u0000\u0153\u0154\u0006\b\uffff\uffff\u0000\u0154"+
		"\u0166\u0001\u0000\u0000\u0000\u0155\u0156\u0005\u0017\u0000\u0000\u0156"+
		"\u0157\u0003\u0010\b\n\u0157\u0158\u0006\b\uffff\uffff\u0000\u0158\u0166"+
		"\u0001\u0000\u0000\u0000\u0159\u015a\u0005\u0018\u0000\u0000\u015a\u015b"+
		"\u0003\u0010\b\t\u015b\u015c\u0006\b\uffff\uffff\u0000\u015c\u0166\u0001"+
		"\u0000\u0000\u0000\u015d\u015e\u0005+\u0000\u0000\u015e\u0166\u0006\b"+
		"\uffff\uffff\u0000\u015f\u0160\u0005-\u0000\u0000\u0160\u0166\u0006\b"+
		"\uffff\uffff\u0000\u0161\u0162\u0005,\u0000\u0000\u0162\u0166\u0006\b"+
		"\uffff\uffff\u0000\u0163\u0164\u0005.\u0000\u0000\u0164\u0166\u0006\b"+
		"\uffff\uffff\u0000\u0165\u013e\u0001\u0000\u0000\u0000\u0165\u0144\u0001"+
		"\u0000\u0000\u0000\u0165\u014a\u0001\u0000\u0000\u0000\u0165\u014e\u0001"+
		"\u0000\u0000\u0000\u0165\u0155\u0001\u0000\u0000\u0000\u0165\u0159\u0001"+
		"\u0000\u0000\u0000\u0165\u015d\u0001\u0000\u0000\u0000\u0165\u015f\u0001"+
		"\u0000\u0000\u0000\u0165\u0161\u0001\u0000\u0000\u0000\u0165\u0163\u0001"+
		"\u0000\u0000\u0000\u0166\u0187\u0001\u0000\u0000\u0000\u0167\u0168\n\b"+
		"\u0000\u0000\u0168\u0169\u0007\u0000\u0000\u0000\u0169\u016a\u0003\u0010"+
		"\b\t\u016a\u016b\u0006\b\uffff\uffff\u0000\u016b\u0186\u0001\u0000\u0000"+
		"\u0000\u016c\u016d\n\u0007\u0000\u0000\u016d\u016e\u0007\u0001\u0000\u0000"+
		"\u016e\u016f\u0003\u0010\b\b\u016f\u0170\u0006\b\uffff\uffff\u0000\u0170"+
		"\u0186\u0001\u0000\u0000\u0000\u0171\u0172\n\u0006\u0000\u0000\u0172\u0173"+
		"\u0007\u0002\u0000\u0000\u0173\u0174\u0003\u0010\b\u0007\u0174\u0175\u0006"+
		"\b\uffff\uffff\u0000\u0175\u0186\u0001\u0000\u0000\u0000\u0176\u0177\n"+
		"\u0005\u0000\u0000\u0177\u0178\u0007\u0003\u0000\u0000\u0178\u0179\u0003"+
		"\u0010\b\u0006\u0179\u017a\u0006\b\uffff\uffff\u0000\u017a\u0186\u0001"+
		"\u0000\u0000\u0000\u017b\u017c\n\r\u0000\u0000\u017c\u017d\u0005\u0013"+
		"\u0000\u0000\u017d\u017e\u0003\u0010\b\u0000\u017e\u017f\u0005\u0014\u0000"+
		"\u0000\u017f\u0180\u0006\b\uffff\uffff\u0000\u0180\u0186\u0001\u0000\u0000"+
		"\u0000\u0181\u0182\n\f\u0000\u0000\u0182\u0183\u0005\u0015\u0000\u0000"+
		"\u0183\u0184\u0005.\u0000\u0000\u0184\u0186\u0006\b\uffff\uffff\u0000"+
		"\u0185\u0167\u0001\u0000\u0000\u0000\u0185\u016c\u0001\u0000\u0000\u0000"+
		"\u0185\u0171\u0001\u0000\u0000\u0000\u0185\u0176\u0001\u0000\u0000\u0000"+
		"\u0185\u017b\u0001\u0000\u0000\u0000\u0185\u0181\u0001\u0000\u0000\u0000"+
		"\u0186\u0189\u0001\u0000\u0000\u0000\u0187\u0185\u0001\u0000\u0000\u0000"+
		"\u0187\u0188\u0001\u0000\u0000\u0000\u0188\u0011\u0001\u0000\u0000\u0000"+
		"\u0189\u0187\u0001\u0000\u0000\u0000\u018a\u018b\u0003\u0010\b\u0000\u018b"+
		"\u0192\u0006\t\uffff\uffff\u0000\u018c\u018d\u0005\t\u0000\u0000\u018d"+
		"\u018e\u0003\u0010\b\u0000\u018e\u018f\u0006\t\uffff\uffff\u0000\u018f"+
		"\u0191\u0001\u0000\u0000\u0000\u0190\u018c\u0001\u0000\u0000\u0000\u0191"+
		"\u0194\u0001\u0000\u0000\u0000\u0192\u0190\u0001\u0000\u0000\u0000\u0192"+
		"\u0193\u0001\u0000\u0000\u0000\u0193\u0013\u0001\u0000\u0000\u0000\u0194"+
		"\u0192\u0001\u0000\u0000\u0000\u0195\u0196\u0005%\u0000\u0000\u0196\u01ad"+
		"\u0006\n\uffff\uffff\u0000\u0197\u0198\u0005&\u0000\u0000\u0198\u01ad"+
		"\u0006\n\uffff\uffff\u0000\u0199\u019a\u0005\'\u0000\u0000\u019a\u01ad"+
		"\u0006\n\uffff\uffff\u0000\u019b\u019c\u0005\u0013\u0000\u0000\u019c\u019d"+
		"\u0005+\u0000\u0000\u019d\u019e\u0005\u0014\u0000\u0000\u019e\u019f\u0003"+
		"\u0014\n\u0000\u019f\u01a0\u0006\n\uffff\uffff\u0000\u01a0\u01ad\u0001"+
		"\u0000\u0000\u0000\u01a1\u01a7\u0005\u0013\u0000\u0000\u01a2\u01a3\u0003"+
		"\u0016\u000b\u0000\u01a3\u01a4\u0006\n\uffff\uffff\u0000\u01a4\u01a6\u0001"+
		"\u0000\u0000\u0000\u01a5\u01a2\u0001\u0000\u0000\u0000\u01a6\u01a9\u0001"+
		"\u0000\u0000\u0000\u01a7\u01a5\u0001\u0000\u0000\u0000\u01a7\u01a8\u0001"+
		"\u0000\u0000\u0000\u01a8\u01aa\u0001\u0000\u0000\u0000\u01a9\u01a7\u0001"+
		"\u0000\u0000\u0000\u01aa\u01ab\u0005\u0014\u0000\u0000\u01ab\u01ad\u0006"+
		"\n\uffff\uffff\u0000\u01ac\u0195\u0001\u0000\u0000\u0000\u01ac\u0197\u0001"+
		"\u0000\u0000\u0000\u01ac\u0199\u0001\u0000\u0000\u0000\u01ac\u019b\u0001"+
		"\u0000\u0000\u0000\u01ac\u01a1\u0001\u0000\u0000\u0000\u01ad\u0015\u0001"+
		"\u0000\u0000\u0000\u01ae\u01af\u0005\n\u0000\u0000\u01af\u01b0\u0005."+
		"\u0000\u0000\u01b0\u01b6\u0006\u000b\uffff\uffff\u0000\u01b1\u01b2\u0005"+
		"\t\u0000\u0000\u01b2\u01b3\u0005.\u0000\u0000\u01b3\u01b5\u0006\u000b"+
		"\uffff\uffff\u0000\u01b4\u01b1\u0001\u0000\u0000\u0000\u01b5\u01b8\u0001"+
		"\u0000\u0000\u0000\u01b6\u01b4\u0001\u0000\u0000\u0000\u01b6\u01b7\u0001"+
		"\u0000\u0000\u0000\u01b7\u01b9\u0001\u0000\u0000\u0000\u01b8\u01b6\u0001"+
		"\u0000\u0000\u0000\u01b9\u01ba\u0005\u0005\u0000\u0000\u01ba\u01bb\u0003"+
		"\u0014\n\u0000\u01bb\u01bc\u0005\u000b\u0000\u0000\u01bc\u01bd\u0006\u000b"+
		"\uffff\uffff\u0000\u01bd\u0017\u0001\u0000\u0000\u0000\u01be\u01bf\u0005"+
		"%\u0000\u0000\u01bf\u01c5\u0006\f\uffff\uffff\u0000\u01c0\u01c1\u0005"+
		"&\u0000\u0000\u01c1\u01c5\u0006\f\uffff\uffff\u0000\u01c2\u01c3\u0005"+
		"\'\u0000\u0000\u01c3\u01c5\u0006\f\uffff\uffff\u0000\u01c4\u01be\u0001"+
		"\u0000\u0000\u0000\u01c4\u01c0\u0001\u0000\u0000\u0000\u01c4\u01c2\u0001"+
		"\u0000\u0000\u0000\u01c5\u0019\u0001\u0000\u0000\u0000\u001e\u001f3;G"+
		"V^qy\u008b\u0093\u00a5\u00ad\u00b2\u00c1\u00cd\u00df\u00f6\u0103\u0111"+
		"\u012d\u0138\u013c\u0165\u0185\u0187\u0192\u01a7\u01ac\u01b6\u01c4";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}