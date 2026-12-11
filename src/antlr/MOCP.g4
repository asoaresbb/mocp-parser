grammar MOCP;

@header {
package generated;
}

programa
    : prototipo* declaracaoGlobal* funcao+ EOF
    ;

prototipo
    : tipo retornoNome LPAREN parametrosDecl RPAREN SEMI
    ;

funcao
    : tipo retornoNome LPAREN parametrosDecl RPAREN bloco
    ;

retornoNome
    : PRINCIPAL
    | ID
    ;

declaracaoGlobal
    : declaracaoVar SEMI
    ;

bloco
    : LBRACE instrucao* RBRACE
    ;

instrucao
    : declaracaoVar SEMI
    | atribuicao SEMI
    | chamadaFuncao SEMI
    | retorno SEMI
    | seInstrucao
    | enquantoInstrucao
    | paraInstrucao
    | bloco
    | SEMI
    ;

seInstrucao
    : SE LPAREN condicao RPAREN bloco (SENAO bloco)?
    ;

enquantoInstrucao
    : ENQUANTO LPAREN condicao RPAREN bloco
    ;

paraInstrucao
    : PARA LPAREN paraInit? SEMI condicao? SEMI paraUpdate? RPAREN bloco
    ;

paraInit
    : atribuicao
    | declaracaoVar
    ;

paraUpdate
    : atribuicao
    ;

retorno
    : RETORNAR expr?
    ;

declaracaoVar
    : tipo declarador (COMMA declarador)*
    ;

declarador
    : ID dimensoes? (ASSIGN inicializador)?
    ;

dimensoes
    : LBRACK expr? RBRACK
    ;

inicializador
    : expr
    | LBRACE listaInicializadores? RBRACE
    ;

listaInicializadores
    : inicializador (COMMA inicializador)*
    ;

parametrosDecl
    : VAZIO
    | parametro (COMMA parametro)*
    |
    ;

parametro
    : tipo ID? dimensoes?
    ;

atribuicao
    : acesso ASSIGN expr
    ;

acesso
    : ID indice*
    ;

indice
    : LBRACK expr RBRACK
    ;

chamadaFuncao
    : nomeFuncao LPAREN argumentos? RPAREN
    ;

nomeFuncao
    : ID
    | LER
    | LERC
    | LERS
    | ESCREVER
    | ESCREVERC
    | ESCREVERV
    | ESCREVERS
    ;

argumentos
    : expr (COMMA expr)*
    ;

condicao
    : expr
    ;

expr
    : orExpr
    ;

orExpr
    : andExpr (OR andExpr)*
    ;

andExpr
    : equalityExpr (AND equalityExpr)*
    ;

equalityExpr
    : relationalExpr ((EQ | NEQ) relationalExpr)*
    ;

relationalExpr
    : additiveExpr ((LT | LE | GT | GE) additiveExpr)*
    ;

additiveExpr
    : multiplicativeExpr ((PLUS | MINUS) multiplicativeExpr)*
    ;

multiplicativeExpr
    : unaryExpr ((MULT | DIV | MOD) unaryExpr)*
    ;

unaryExpr
    : NOT unaryExpr
    | MINUS unaryExpr
    | castExpr
    ;

castExpr
    : LPAREN tipoBase RPAREN unaryExpr
    | primaryExpr
    ;

primaryExpr
    : literal
    | acesso
    | chamadaFuncao
    | LPAREN expr RPAREN
    ;

literal
    : INT_LITERAL
    | REAL_LITERAL
    | STRING_LITERAL
    | CHAR_LITERAL
    ;

tipo
    : tipoBase
    ;

tipoBase
    : INTEIRO
    | REAL
    | VAZIO
    ;

INTEIRO     : 'inteiro';
REAL        : 'real';
VAZIO       : 'vazio';
PRINCIPAL   : 'principal';

SE          : 'se';
SENAO       : 'senao';
ENQUANTO    : 'enquanto';
PARA        : 'para';
RETORNAR    : 'retornar';

LER         : 'ler';
LERC        : 'lerc';
LERS        : 'lers';
ESCREVER    : 'escrever';
ESCREVERC   : 'escreverc';
ESCREVERV   : 'escreverv';
ESCREVERS   : 'escrevers';

OR          : '||';
AND         : '&&';
NOT         : '!';

EQ          : '==';
NEQ         : '!=';
LE          : '<=';
GE          : '>=';
LT          : '<';
GT          : '>';

ASSIGN      : '=';
PLUS        : '+';
MINUS       : '-';
MULT        : '*';
DIV         : '/';
MOD         : '%';

LPAREN      : '(';
RPAREN      : ')';
LBRACE      : '{';
RBRACE      : '}';
LBRACK      : '[';
RBRACK      : ']';
SEMI        : ';';
COMMA       : ',';

INT_LITERAL
    : [0-9]+
    ;

REAL_LITERAL
    : [0-9]+ '.' [0-9]+
    ;

STRING_LITERAL
    : '"' ( '\\' . | ~["\\\r\n] )* '"'
    ;

CHAR_LITERAL
    : '\'' ( '\\' . | ~['\\\r\n] ) '\''
    ;

ID
    : [a-zA-Z_][a-zA-Z_0-9]*
    ;

KW_INT      : 'int';
KW_DOUBLE   : 'double';
KW_VOID     : 'void';
KW_MAIN     : 'main';
KW_IF       : 'if';
KW_ELSE     : 'else';
KW_WHILE    : 'while';
KW_FOR      : 'for';
KW_RETURN   : 'return';
KW_READ     : 'read';
KW_READC    : 'readc';
KW_READS    : 'reads';
KW_WRITE    : 'write';
KW_WRITEC   : 'writec';
KW_WRITEV   : 'writev';
KW_WRITES   : 'writes';

LINE_COMMENT
    : '//' ~[\r\n]* -> skip
    ;

BLOCK_COMMENT
    : '/*' .*? '*/' -> skip
    ;

WS
    : [ \t\r\n]+ -> skip
    ;