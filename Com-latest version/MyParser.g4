
parser grammar MyParser;

options { tokenVocab= MyLexer; }



project : imports* (class_declaration | statement|storeDecl)* component;

imports : WS* IMPORT WS* OPEN_CURLY WS* (COMPONENT| IDENTIFIER WS* (COMMA WS* IDENTIFIER)*)
 WS* CLOSE_CURLY WS* FROM WS* STRING WS* SEMICOLEN;





class_declaration
    : WS* EXPORT WS* STRUCTURE? WS* name=structure_name WS* OPEN_CURLY
        WS* (variable_statement | let_declaration | function | array_declaration | parameters|state_declaration|state_mutation)*
      WS* CLOSE_CURLY
    ;



structure_name : name=IDENTIFIER;

parameters : WS* name=IDENTIFIER WS* (EQUAL | COLON) WS* type=data_type WS* (WALL WS* UNDEFINED)* WS* SEMICOLEN;

data_type : (STRING_WORD | NUMBER_WORD | BOOL_WORD | type_id=IDENTIFIER(OPEN_SQUARE CLOSE_SQUARE)? );

array_declaration : WS* name=array_name WS* COLON WS* type=data_type WS* OPEN_SQUARE WS* CLOSE_SQUARE
 WS* EQUAL WS* OPEN_SQUARE WS* ( WS* items+=array_elements WS* (COMMA WS* items+=array_elements)*)? WS* CLOSE_SQUARE WS* SEMICOLEN;

array_name : WS* name=IDENTIFIER WS*;

array_elements : (array_literal | object_literal | array);

function
    : WS* name=function_name
      WS* OPEN_BRACKET
      WS* ( params+=fun_param WS* (COMMA WS* params+=fun_param)* )?
      WS* CLOSE_BRACKET
      WS* (COLON WS* data_type)?
      WS* (SEMICOLEN | function_body)
    ;
 function_call
     : IDENTIFIER OPEN_BRACKET args? CLOSE_BRACKET ;




function_name : name=IDENTIFIER;

fun_param
    : WS* name=IDENTIFIER (WS* COLON WS* type=IDENTIFIER)?
    ;

function_body
    : WS* OPEN_CURLY WS* stmts+=statement* WS* CLOSE_CURLY
    ;


let_declaration : WS* LET WS* name=IDENTIFIER WS* (COLON WS* type=data_type)? (EQUAL WS* value)? WS* SEMICOLEN;

statement
    : variable_statement
    | let_declaration
    | assignment_statement
    | function
    | condition_statement
    | return_statement
    | expression_statement
;


variable_statement
    : WS* variable WS* EQUAL WS* value WS* SEMICOLEN?
    ;

assignment_statement
    : variable WS* EQUAL WS* expr WS* SEMICOLEN?
    ;
variable
 : ( WS* base=IDENTIFIER ( WS* OPEN_SQUARE WS* value WS* CLOSE_SQUARE)+
   | WS* IDENTIFIER WS* QOUSTION_MARK? WS* POINT WS* IDENTIFIER
   | WS* id=IDENTIFIER
    |navigation_statement
    |WS* base=IDENTIFIER (
             WS* POINT WS* IDENTIFIER (WS* OPEN_BRACKET (expr (COMMA expr)*)? CLOSE_BRACKET)?
         )*
         | WS* THIS (
                  WS* POINT WS* IDENTIFIER (WS* OPEN_BRACKET (expr (COMMA expr)*)? CLOSE_BRACKET)?
              )*
   | WS* THIS (WS* POINT WS* IDENTIFIER)*
   );


value
    : arrowFunction
    | variable
    | UNDEFINED
    | NUMBER
    | STRING
    | BOOL
    | method
    | array_literal
    | object_literal
    | array

    ;


method
    : variable WS* OPEN_BRACKET WS* (value WS* (COMMA WS* value)*)? WS* CLOSE_BRACKET;


array_literal : WS* OPEN_SQUARE ( WS* vals+=value WS* (COMMA WS* vals+=value)*)? WS* CLOSE_SQUARE;

object_literal : WS* OPEN_CURLY ( WS* name+=IDENTIFIER WS* COLON WS* type+=value
 WS* (WS* COMMA WS* IDENTIFIER WS* COLON WS* value WS*)*)? WS* CLOSE_CURLY;

array : WS* (items+=(STRING | NUMBER | BOOL | IDENTIFIER)) WS* (WS* COMMA WS* items+=(STRING | NUMBER | BOOL | IDENTIFIER) WS*)*;

args
    : expr (WS* COMMA WS* expr)* ;


condition_statement : if (else)* ;

expression_statement
    : expression SEMICOLEN?
    ;
expression
    : variable EQUAL expr
    | expr
    ;
    expr
        : expr PLUS expr
        | expr MINUS expr
        | expr STAR expr
        | expr SLASH expr
        | expr STRICT_EQ expr
        | expr EQ expr
        | expr NOT_EQ expr
        | expr '?' expr ':' expr
        | value
        ;


    arrowFunction
        : arrowParamList WS* '=>' WS* arrowBody
        ;

        arrowParamList
              : arrow_param
                | '(' WS* (arrow_param (WS* ',' WS* arrow_param)*)? WS* ')'
                ;
arrowBody
    : expression
    | function_body
    ;
    arrow_param
        : IDENTIFIER (QOUSTION_MARK)? (COLON IDENTIFIER)?
        ;


leftOperations:  NOT | MINUS | PLUS | PLUS PLUS | MINUS MINUS;

rightOperations: PLUS PLUS | MINUS MINUS;

fullOperation: AND | OR | operators | comparator;

operators: MULTI | DIV | MOD | PLUS | MINUS;

comparator: BIGGER (EQUAL)? | SMALLER (EQUAL)? | NOT EQUAL (EQUAL)? | EQUAL EQUAL (EQUAL)?;

if : WS* IF WS* OPEN_BRACKET WS* expression WS* CLOSE_BRACKET WS* OPEN_CURLY  WS* statement* WS* CLOSE_CURLY;

else : WS* ELSE (WS* OPEN_BRACKET WS* expression WS* CLOSE_BRACKET)? WS* OPEN_CURLY WS* statement* WS* CLOSE_CURLY;

return_statement
    : WS* RETURN WS* expression? WS* SEMICOLEN?
;


component : WS* AT COMPONENT WS* OPEN_BRACKET WS* OPEN_CURLY WS* comp_attributes?
 WS* CLOSE_CURLY WS* CLOSE_BRACKET WS* class_declaration* WS*;

comp_attributes : selector template;

selector : WS* SELECTOR WS* COLON WS* STRING WS* COMMA;

template : WS* TEMPLATE WS* COLON WS* BACKQOUT html? BACKQOUT WS* COMMA? ;

html: WS* elements* WS*;

elements : htmlChardata |htmlElement ;

htmlElement
    : WS* OPEN_TAG WS* IDENTIFIER WS* html_attributes_list WS*
      ( SLASH WS* CLOSE_TAG
      | WS* CLOSE_TAG WS* elements* WS* OPEN_TAG WS* SLASH WS* IDENTIFIER WS* CLOSE_TAG
      )
    ;


htmlChardata
    : ( interpolation
      | IDENTIFIER
      | STRING
      | NUMBER
      | MINUS
      | COLON
      | POINT
      | COMMA
      | OPEN_SQUARE
      | CLOSE_SQUARE
      | OPEN_BRACKET
      | CLOSE_BRACKET
      | AT
      | SLASH
      )+
    ;


html_attributes
    : (event | ngfor | ngif | attributes)
    ;
html_attributes_list
        : html_attributes*
        ;

interpolation
    : WS* OPEN_CURLY WS* OPEN_CURLY ( WS* ( parameter | expr ) WS* pipe? )? WS* CLOSE_CURLY WS* CLOSE_CURLY
    ;

reactive_parameter
    : IDENTIFIER (WS* POINT WS* IDENTIFIER)*
    ;


parameter
    : IDENTIFIER (WS* POINT WS* IDENTIFIER)*
    ;

pipe :( WS* WALL WS* pipe_names | WS* WALL WS* pipe_names WS* (COLON WS* argus+=value WS*)+);

pipe_names : (DATE | UPPER_CASE | LOWER_CASE | TITLE_CASE | CURRENCY | DECIMAL | PERCENT | JSON | IDENTIFIER);

attributes : ( WS* IDENTIFIER WS* EQUAL WS* STRING WS*
             | WS* OPEN_SQUARE WS* IDENTIFIER WS* CLOSE_SQUARE WS* EQUAL WS* value WS*);

dircetive
    : WS* STAR WS* (ngif | ngfor)
    ;


ngfor : STAR NG_FOR EQUAL expression ;




ngif
    : STAR NG_IF EQUAL expression
    ;


event
    : OPEN_BRACKET IDENTIFIER CLOSE_BRACKET EQUAL (STRING | navigation_statement | function_call)
    ;

state_declaration
    : WS* STATE WS* IDENTIFIER (COLON data_type)? WS* (EQUAL value)? WS* (COMMA|SEMICOLEN)?
    ;
navigation_statement
    : GO_TO WS* IDENTIFIER
    ;
state_mutation
    : IDENTIFIER EQUAL expression
    | IDENTIFIER POINT IDENTIFIER EQUAL expression
    | IDENTIFIER POINT IDENTIFIER POINT IDENTIFIER OPEN_BRACKET args? CLOSE_BRACKET
    ;


storeDecl
  : 'store' IDENTIFIER OPEN_CURLY
        stateBlock
        actionsBlock?
        reducerBlock?
        selectorsBlock?
    CLOSE_CURLY
  ;
stateBlock
  : 'state' OPEN_CURLY (stateVar (SEMICOLEN | COMMA))* CLOSE_CURLY
  ;

stateVar
  : IDENTIFIER ('=' | COLON) expr
  ;
actionsBlock
  : 'actions' OPEN_CURLY (actionDecl (SEMICOLEN | COMMA))* CLOSE_CURLY
  ;

actionDecl
  : IDENTIFIER '=' (function|arrowFunction)
  ;
  reducerBlock
    : 'reducer' OPEN_CURLY (reducerDecl (SEMICOLEN | COMMA))* CLOSE_CURLY
    ;

  reducerDecl
    : IDENTIFIER COLON (function|arrowFunction)
    ;
selectorsBlock
  : 'selectors' OPEN_CURLY (selectorDecl (SEMICOLEN | COMMA))* CLOSE_CURLY
  ;

selectorDecl
  : IDENTIFIER '=' (function|arrowFunction)
  ;


















