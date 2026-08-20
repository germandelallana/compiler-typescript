grammar TSmm;	


@header{
import ast.expressions.*;
import ast.definitions.*;
import ast.statements.*;
import ast.types.*;
import ast.*;
}


program returns [Program ast] locals [List<Definition> defs = new ArrayList<>()]:
(definitions {$defs.addAll($definitions.ast);})* definition_of_main {$defs.add($definition_of_main.ast);} { $ast = new Program($defs);} EOF
;

definition_of_main returns [FunctionDefinition ast] locals [List<Statement> stmts = new ArrayList<Statement>()]:
'function' M='main' '(' ')' ':' 'void' '{'
(var_definitions {$stmts.addAll($var_definitions.ast);})* (statements{$stmts.addAll($statements.ast);})* '}'
{$ast = new FunctionDefinition($M.getLine(), $M.getCharPositionInLine()+1, $M.text, new FunctionType(VoidType.getInstance(), new ArrayList<VariableDefinition>()),
   $stmts);}
;


definitions returns [List<Definition> ast = new ArrayList<Definition>()]:
            var_definitions {$ast.addAll($var_definitions.ast);}
            | func_definition{$ast.add($func_definition.ast);}

;


func_definition returns [FunctionDefinition ast] locals[List<Statement> stmts1 = new ArrayList<>(),
List<Statement> stmts2 = new ArrayList<>(), List<Statement> stmts3 = new ArrayList<>(), List<Statement> stmts4= new ArrayList<>()]:
'function' ID1=ID '(' p1=params')' ':'
                t1=type_simple '{' ((v1=var_definitions{$stmts1.addAll($v1.ast);}))* (s1=statements{$stmts1.addAll($s1.ast);})* '}'{$ast = new FunctionDefinition($ID1.getLine(), $ID1.getCharPositionInLine()+1,
                $ID1.text, new FunctionType($t1.ast, $p1.ast),$stmts1);}
                | 'function' ID2=ID '(' p2=params')' ':' 'void' '{' ((v2=var_definitions{$stmts2.addAll($v2.ast);}))*(s2=statements{$stmts2.addAll($s2.ast);})* '}'
                {$ast = new FunctionDefinition($ID2.getLine(), $ID2.getCharPositionInLine()+1, $ID2.text, new FunctionType(VoidType.getInstance(),$p2.ast),$stmts2);}
                | 'function' ID3=ID '(' ')' ':'
                                  t2=type_simple '{'((v3=var_definitions{$stmts3.addAll($v3.ast);}))*(s3=statements{$stmts3.addAll($s3.ast);})* '}'{$ast = new FunctionDefinition($ID3.getLine(), $ID3.getCharPositionInLine()+1,
                                  $ID3.text, new FunctionType($t2.ast, new ArrayList<VariableDefinition>()),$stmts3);}
                |
                'function' ID4=ID '(' ')' ':' 'void' '{'((v4=var_definitions{$stmts4.addAll($v4.ast);}))*(s4=statements{$stmts4.addAll($s4.ast);})* '}'{$ast = new FunctionDefinition($ID4.getLine(), $ID4.getCharPositionInLine()+1,
                       $ID4.text, new FunctionType(VoidType.getInstance(), new ArrayList<VariableDefinition>()),$stmts4);}

;
params returns [List<VariableDefinition> ast = new ArrayList<VariableDefinition>()]:
(ID1=ID ':' t1=type_simple{$ast.add(new VariableDefinition($ID1.getLine(), $ID1.getCharPositionInLine()+1, $t1.ast, $ID1.text));}
((',' ID2=ID ':' t2=type_simple){$ast.add(new VariableDefinition($ID2.getLine(), $ID2.getCharPositionInLine()+1, $t2.ast, $ID2.text));})*)
;
var_definitions returns [List<VariableDefinition> ast = new ArrayList<VariableDefinition>()] locals [List<Variable> vars = new ArrayList<>()]:
'let' ID1=ID {$vars.add(new Variable($ID1.getLine(), $ID1.getCharPositionInLine()+1, $ID1.text));} ((',' ID2=ID){$vars.add(
new Variable($ID2.getLine(),$ID2.getCharPositionInLine()+1, $ID2.text));})* ':' type ';'
{$vars.forEach(var -> $ast.add(new VariableDefinition(var.getLine(), var.getColumn(), $type.ast,var.getName())));}
;

statements returns [List<Statement> ast = new ArrayList<>()] locals [List<Statement> stmts = new ArrayList<Statement>(),
List<Statement> stmts2 = new ArrayList<Statement>(), List<Statement> stmts3 = new ArrayList<Statement>(), List<Statement> stmts4 = new ArrayList<Statement>(),
List<Statement> stmts5 = new ArrayList<Statement>()]:
            'while''(' expression ')' '{' (statements {$stmts.addAll($statements.ast);})*'}'{$ast.add(new While($expression.ast.getLine(),
            $expression.ast.getColumn(), $expression.ast, $stmts));}
            | 'while' '(' expression ')' statements {$stmts2.addAll($statements.ast);} {$ast.add(new While($expression.ast.getLine(),$expression.ast.getColumn(),
            $expression.ast, $stmts2));}
            | 'if' '(' expression')' b1=block  ('else' b2=block {$stmts3= $b2.ast;})? {$ast.add(new IfElse($expression.ast.getLine(),
            $expression.ast.getColumn(), $expression.ast, $b1.ast, $stmts3));}
            | 'input' e1=expression{$ast.add(new Input($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast));} (','e2=expression{$ast.add(new Input($e2.ast.getLine(), $e2.ast.getColumn(), $e2.ast));})*';'
            | 'log' e1=expression{$ast.add(new Log($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast));} (','e2=expression{$ast.add(new Log($e2.ast.getLine(), $e2.ast.getColumn(), $e2.ast));})*';'
            | e1=expression '=' e2=expression';'{$ast.add(new Assignment($e1.ast.getLine(), $e2.ast.getColumn(), $e1.ast, $e2.ast));}
            | ID '(' arguments')' ';'{$ast.add(new Invocation($ID.getLine(), $ID.getCharPositionInLine()+1,
                                              new Variable($ID.getLine(), $ID.getCharPositionInLine()+1, $ID.text),$arguments.ast));}
            | ID '('')' ';'{$ast.add(new Invocation($ID.getLine(), $ID.getCharPositionInLine()+1,
                                                            new Variable($ID.getLine(), $ID.getCharPositionInLine()+1, $ID.text),new ArrayList<Expression>()));}
            | 'return' expression ';'{$ast.add(new Return($expression.ast.getLine(), $expression.ast.getColumn(),$expression.ast));}
;


block returns [List<Statement> ast = new ArrayList<Statement>()]:
             s1=statements {$ast.addAll($s1.ast);}
          |  '{' (s2=statements {$ast.addAll($s2.ast);})* '}'
;

expression returns [Expression ast] locals [List<Expression> exps = new ArrayList<>()]:
        '('expression ')'{$ast = $expression.ast;}
        | ID '(' arguments')'{$ast = new Invocation($ID.getLine(), $ID.getCharPositionInLine()+1,
        new Variable($ID.getLine(), $ID.getCharPositionInLine()+1, $ID.text),$arguments.ast);}
        | ID '('')'{$ast = new Invocation($ID.getLine(), $ID.getCharPositionInLine()+1,
                new Variable($ID.getLine(), $ID.getCharPositionInLine()+1, $ID.text),new ArrayList<Expression>());}
        | e1=expression '['e2=expression']' { $ast = new ArrayAccess($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast, $e2.ast);}
        | e1=expression '.' ID { $ast = new FieldAccess($e1.ast.getLine(), $e1.ast.getColumn(), $e1.ast, $ID.text);}
        | '(' expression 'as' type_simple ')'{ $ast = new Cast($expression.ast.getLine(), $expression.ast.getColumn(), $expression.ast, $type_simple.ast);}
        | '-' expression{$ast = new UnaryMinus($expression.ast.getLine(), $expression.ast.getColumn(), $expression.ast);}
        | '!' expression {$ast = new UnaryNot($expression.ast.getLine(), $expression.ast.getColumn(), $expression.ast);}
        | e1=expression OP=('*'|'/'|'%') e2=expression { $ast = new Arithmetic($e1.ast.getLine(), $e1.ast.getColumn(), $OP.text ,$e1.ast, $e2.ast);}
        | e1=expression OP=('+'|'-') e2=expression { $ast = new Arithmetic($e1.ast.getLine(), $e1.ast.getColumn(), $OP.text,$e1.ast, $e2.ast);}
        | e1=expression OP=('>' | '>=' | '<' | '<=' | '!=' | '==') e2=expression{$ast = new Comparative($e1.ast.getLine(), $e1.ast.getColumn(), $OP.text,
        $e1.ast, $e2.ast);}
        | e1=expression OP=('&&' | '||') e2=expression {$ast = new Logical($e1.ast.getLine(), $e1.ast.getColumn(), $OP.text, $e1.ast, $e2.ast);}
        | INT_CONSTANT { $ast = new IntLiteral($INT_CONSTANT.getLine(), $INT_CONSTANT.getCharPositionInLine()+1,
        LexerHelper.lexemeToInt($INT_CONSTANT.text)); }
        | CHAR_CONSTANT { $ast = new CharLiteral($CHAR_CONSTANT.getLine(), $CHAR_CONSTANT.getCharPositionInLine()+1,
        LexerHelper.lexemeToChar($CHAR_CONSTANT.text));}
        | REAL_CONSTANT { $ast = new NumberLiteral($REAL_CONSTANT.getLine(), $REAL_CONSTANT.getCharPositionInLine()+1,
         LexerHelper.lexemeToReal($REAL_CONSTANT.text));}
        | ID { $ast = new Variable($ID.getLine(), $ID.getCharPositionInLine()+1, $ID.text);}

;

arguments returns [List<Expression> ast = new ArrayList<Expression>()]:
 e1=expression {$ast.add($e1.ast);} (',' e2=expression{$ast.add($e2.ast);})*
;

type returns [Type ast] locals [List<RecordField> fields = new ArrayList<RecordField>();]:
    'int' { $ast = IntType.getInstance();}
    | 'char' { $ast = CharType.getInstance();}
    | 'number' { $ast = NumberType.getInstance();}
    | '[' INT_CONSTANT ']' type { $ast = new ArrayType(LexerHelper.lexemeToInt($INT_CONSTANT.text), $type.ast);}
    | '[' (record_fields {$fields.addAll($record_fields.ast);})*']' {$ast = new RecordType($fields);}
;

record_fields returns [List<RecordField> ast = new ArrayList<>()] locals [List<Variable> vars = new ArrayList<>()]:
    'let' ID1=ID {$vars.add(new Variable($ID1.getLine(), $ID1.getCharPositionInLine()+1, $ID1.text));}
    (',' ID2=ID{$vars.add(new Variable($ID2.getLine(),$ID2.getCharPositionInLine()+1, $ID2.text));})*':' type ';'
    {$vars.forEach(var -> $ast.add(new RecordField(var.getLine(), var.getColumn(),var.getName(),$type.ast)));}
;

type_simple returns [Type ast]:
    'int'{ $ast = IntType.getInstance();}
    | 'char' { $ast = CharType.getInstance();}
    | 'number' { $ast = NumberType.getInstance();}
;

//----------------------------------
WHITES:  [ \n\t\r]+ -> skip
;

COMMENT_MULTILINE: '/*'.*?'*/' -> skip
;

COMMENT_LINE: '//'.*?('\n' | EOF) -> skip
;

fragment
BASE: INT_CONSTANT'.'INT_CONSTANT?
      | INT_CONSTANT?'.'INT_CONSTANT+

;

fragment
EXP: [eE][-+]?INT_CONSTANT
;

INT_CONSTANT: [1-9][0-9]*
            | '0'
            ;

REAL_CONSTANT: BASE EXP?
                | INT_CONSTANT EXP
;

CHAR_CONSTANT: '\''.'\''
    |  '\'\\'[nt]'\''
    | '\'\\'[0-9]*'\''
	;

ID:[_a-zA-Z][a-zA-Z0-9_]*
;