ID      = 23010927
LEXER   = $(ID)_lexer.l
PARSER  = $(ID)_parser.y
PHASE2  = $(ID)_phase2.java
PHASE3  = $(ID)_phase3.java

CC      = gcc
CFLAGS  = -Wall -Wextra
LIBS    = -lfl
TARGET  = calculator

LEX_C   = lex.yy.c
PAR_C   = $(ID)_parser.tab.c
PAR_H   = $(ID)_parser.tab.h

#  Phase 1: Flex/Bison 
phase1: $(TARGET)

$(TARGET): $(LEX_C) $(PAR_C)
	$(CC) $(CFLAGS) $(PAR_C) $(LEX_C) -o $(TARGET) $(LIBS)

$(LEX_C): $(LEXER) $(PAR_H)
	flex $(LEXER)

$(PAR_C) $(PAR_H): $(PARSER)
	bison -d $(PARSER)

run1: phase1
	./$(TARGET)

# Phase 2: Java 
phase2: $(PHASE2)
	javac $(PHASE2)

run2: phase2
	java Main

# Phase 3: Java 
phase3: $(PHASE3)
	javac $(PHASE3)

run3: phase3
	java Main


# Clean
clean:
	rm -f $(TARGET) $(LEX_C) $(PAR_C) $(PAR_H) *.class

.PHONY: phase1 phase2 run1 run2 clean