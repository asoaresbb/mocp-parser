# mocp-parser

A lexer and parser for MOCP ("My Own C em Português"), a small C-like language with Portuguese keywords, built with ANTLR 4.

Given a `.mocp` file, the program prints the parse tree when the file is valid, or each syntax error with its line and column when it isn't.

```
inteiro fact(inteiro k) {
    se (k <= 1) {
        retornar 1;
    } senao {
        retornar k * fact(k - 1);
    }
}
```

```
$ java -cp "antlr-4.13.0-complete.jar:out" antlrapp.Main tests/teste3_invalido.mocp
Ficheiro: tests/teste3_invalido.mocp

Erro sintático na linha 1, coluna 0: mismatched input 'int' expecting {'inteiro', 'real', 'vazio'}

Programa inválido.
Total de erros: 1
```

## The language

- Keywords are in Portuguese: `inteiro`, `real`, `vazio`, `se`, `senao`, `enquanto`, `para`, `retornar`, `principal`, and the I/O functions `ler`, `lerc`, `lers`, `escrever`, `escreverc`, `escreverv` and `escrevers`.
- The original C keywords (`int`, `double`, `void`, `main`, `if`, `else`, `while`, `for`, `return`) and their I/O functions (`read`, `write` and the rest) are syntax errors.
- Every control block must use braces.

The grammar is [`src/antlr/MOCP.g4`](src/antlr/MOCP.g4). The program's own messages are in Portuguese, like the language.

## Running

You need Java 21 and the ANTLR 4.13.0 complete jar, which isn't included. Download `antlr-4.13.0-complete.jar` from [antlr.org/download](https://www.antlr.org/download.html) into the project root, then:

```sh
mkdir -p out
javac -cp antlr-4.13.0-complete.jar -d out $(find src -name "*.java")
java -cp "antlr-4.13.0-complete.jar:out" antlrapp.Main tests/teste1_valido.mocp
```

On Windows, use `;` instead of `:` in the classpath.

`tests/` has two valid and two invalid programs.

## Structure

| Path | What it is |
| --- | --- |
| `src/antlr/MOCP.g4` | The grammar: lexer and parser rules |
| `src/antlrapp/Main.java` | Reads the file, runs the parser and prints the tree or the errors |
| `src/generated/` | The lexer and parser ANTLR generated from the grammar |
| `tests/` | Sample MOCP programs |

To regenerate the parser after changing the grammar:

```sh
java -jar antlr-4.13.0-complete.jar -visitor -o src/generated -Xexact-output-dir src/antlr/MOCP.g4
```

## Context

Course project for Compilers (Compilação), Universidade Aberta, April 2026: the first part of the assignment, the lexer and the parser. Individual work.

## Licence

MIT. ANTLR is BSD-3-Clause and is downloaded separately.
