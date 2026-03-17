%{
#include <stdio.h>
#include <stdbool.h>

int yylex();
void yyerror(const char *s) { fprintf(stderr, "Error: %s\n", s); }
bool debug = false; // for debugging purposes
bool flag = false;
%}

%union {
    int num; 
    char op; 
    char nline;
    char pern;
}

%token <num> NUMBER
%token <op> OPERATOR1 OPERATOR2
%token <nline> '\n'
%token <pern> '(' ')'
%token Error


%type  <num>  expr1 expr2


%%
block: block line | line;

line: expr1 '\n' {
    if(!flag)
        printf("%d\n", $1);
    flag = false;
    }
    | error '\n' { // handle errorr containning invalid expessions
        yyerrok;
        yyclearin;
    }
    | Error '\n' { // handle errore containnint invalid tokens
        yyerrok;
        yyclearin;
    }
;

expr1: expr2 {
    $$ = $1;
    if(debug)
        printf("%d\n", $$);
    }
    | expr1 OPERATOR1 expr2 {
        $$ = ($2 == '+') ? $1 + $3 : $1 - $3;
        if(debug)
            printf("%d\n", $$);
    }
;

expr2: NUMBER {
        $$ = $1;
    }
    | expr2 OPERATOR2 expr2 {
        switch($2) {
            case '*':
                $$ = $1 * $3;
                break;
            case '/':
                if ($3 == 0){
                    yyerror("Division by zero");
                    flag = true;
                }
                else
                    $$ = $1 / $3;
                break;
        }
    }
    | '(' expr1 ')' { // handle parenthesis by falling back to expr1
        $$ = $2;
    }
;
%%

int main(void) {
    return yyparse();
}