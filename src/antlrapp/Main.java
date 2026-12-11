package antlrapp;

import generated.MOCPLexer;
import generated.MOCPParser;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.RecognitionException;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Uso: java Main <ficheiro.mocp>");
            return;
        }

        String fileName = args[0];

        System.out.println("Ficheiro: " + fileName);
        System.out.println();

        var errorListener = new SimpleErrorListener();

        var input = CharStreams.fromFileName(fileName);
        var lexer = new MOCPLexer(input);
        lexer.removeErrorListeners();
        lexer.addErrorListener(errorListener);

        var tokens = new CommonTokenStream(lexer);
        var parser = new MOCPParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(errorListener);

        var tree = parser.programa();

        if (errorListener.getErrorCount() == 0) {
            System.out.println("Programa válido.");
            System.out.println();
            System.out.println("Árvore sintática:");
            System.out.println(tree.toStringTree(parser));
        } else {
            System.out.println();
            System.out.println("Programa inválido.");
            System.out.println("Total de erros: " + errorListener.getErrorCount());
        }
    }

    private static class SimpleErrorListener extends BaseErrorListener {
        private int errorCount = 0;

        @Override
        public void syntaxError(
                Recognizer<?, ?> recognizer,
                Object offendingSymbol,
                int line,
                int charPositionInLine,
                String msg,
                RecognitionException e
        ) {
            errorCount++;
            System.out.println("Erro sintático na linha " + line + ", coluna " + charPositionInLine + ": " + msg);
        }

        public int getErrorCount() {
            return errorCount;
        }
    }
}