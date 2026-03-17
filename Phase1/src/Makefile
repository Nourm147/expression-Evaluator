
TARGET  = myprogram
LEXER   = lexer.l
PARSER  = parser.y

CC      = gcc
CFLAGS  = -Wall -Wextra
LIBS    = -lfl

LEX_C   = lex.yy.c
PAR_C   = parser.tab.c
PAR_H   = parser.tab.h

all: $(TARGET)

$(TARGET): $(LEX_C) $(PAR_C)
	$(CC) $(CFLAGS) $(PAR_C) $(LEX_C) -o $(TARGET) $(LIBS)

$(LEX_C): $(LEXER) $(PAR_H)
	flex $(LEXER)

$(PAR_C) $(PAR_H): $(PARSER)
	bison -d $(PARSER)

run: all
	./$(TARGET)

clean:
	rm -f $(TARGET) $(LEX_C) $(PAR_C) $(PAR_H)

.PHONY: all run clean