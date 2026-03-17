%{
#include "23010927_parser.tab.h"
%}
%%
[0-9]+ {
    yylval.num = atoi(yytext);
    return NUMBER;
}
[+\-] {
    yylval.op = yytext[0];
    return OPERATOR1;
}
[*\/] {
    yylval.op = yytext[0];
    return OPERATOR2;
}
\n {
    yylval.nline = yytext[0];
    return '\n';
}
\( {
    yylval.pern = yytext[0];
    return '(';
}
\) {
    yylval.pern = yytext[0];
    return ')';
}
[a-zA-Z] {
    return Error;
}
. ;
%%