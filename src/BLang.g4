grammar BLang;

prog: stmts ;

stmts: stmt stmts
    |
    ;

stmt: ID '=' expr ';'
    | 'print' '(' expr ')' ';'
    | 'if' '(' condition ')' '{' stmts '}' 'else' '{' stmts '}'
    | 'while' '(' condition ')' '{' stmts '}'
    | expr ';'
    ;

expr: term
    | expr '+' term
    | expr '-' term
    ;

term: term '*' fac
    | term '/' fac
    | fac
    ;

fac: '(' expr ')'
    | identity
    ;

identity: ID | INT ;

condition: expr boolOp expr ;

boolOp: '<' | '>' | '==' | 'and' | 'or' | 'not';


INT : [0-9]+ ;
ID: [a-zA-Z_][a-zA-Z_0-9]* ;
WS: [ \t\n\r\f]+ -> skip ;