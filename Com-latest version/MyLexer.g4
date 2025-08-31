

lexer grammar MyLexer;


IMPORT : 'import' ;

EXPORT : 'export' ;

STRUCTURE :  ('class' | 'interface') ;

LET : 'let';

STRING_WORD :'string';

BOOL_WORD: 'bool';

NUMBER_WORD: 'number';

UNDEFINED : 'undefined' ;

OPEN_CURLY :  '{' ;

THIS : 'this';

GO_TO      : 'GO_TO';

STATE      : 'state';

STORE     :'store';

ACTION :'actions';

REDUCER :'reducer';

SELECTORS :'selectors';

COMPONENT :  'Component' ;

SELECTOR : 'selector' ;

TEMPLATE : 'template' ;

NG_FOR : 'ngFor' ;

NG_IF : 'ngIf' ;

IF :  'if' ;

ELSE : 'else' ;

RETURN : 'return' ;

DATE : 'date';

UPPER_CASE : 'uppercase';

LOWER_CASE : 'lowercase';

TITLE_CASE : 'titlecase';

CURRENCY : 'currency';

PERCENT : 'percent';

JSON : 'json';

DECIMAL : 'number';

COMMA :  ',' ;

STAR : '*';

OF : 'of' ;

CLOSE_CURLY :  '}' ;

OPEN_TAG :  '<' ;

CLOSE_TAG :  '>' ;

SLASH :  '/' ;

FROM : 'from' ;

//DOUBLE_QOUT :  '"' ;

BACKQOUT :  '`' ;

//QOUT :  '\'' ;

SEMICOLEN :  ';' ;

AT : '@' ;

OPEN_BRACKET :  '('  ;

CLOSE_BRACKET :  ')'  ;

COLON :  ':'  ;

MULTI: '*';

DIV: '/';

MOD: '%';

PLUS: '+';

MINUS: '-';

BIGGER: '<';

SMALLER: '>';

NOT: '!';

AND: '&&';

OR: '||';

OPEN_SQUARE :  '[' ;

CLOSE_SQUARE :  ']' ;

EQ : '==';

STRICT_EQ : '===';

NOT_EQ : '!=';

ARROW : '=>' ;

EQUAL :  '=' ;

POINT :  '.' ;

QOUSTION_MARK : '?' ;


BOOL :  ('true' | 'false') ;

NUMBER : [0-9]+ ('.' [0-9]+)? ;

WALL :  '|' ;

IDENTIFIER : [a-zA-Z_$][a-zA-Z_$0-9]* ;

STRING
    : '"' (~["\r\n])* '"'
    | '\'' (~['\r\n])* '\''
    ;

WS : [ \t\r\n]+ -> skip ;





