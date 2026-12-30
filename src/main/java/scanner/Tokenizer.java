package scanner;

import java.util.ArrayList;
import java.util.List;

public class Tokenizer {

    private Tokenizer() {}

    public static List<Token> scan(final String input) {

        final List<Token> tokens = new ArrayList<>();

        for (int i = 0; i < input.length(); i++) {

            char c = input.charAt(i);

            if (!Character.isWhitespace(c)) {

                final var token = switch (c) {

                    case '|' -> OperationToken.OR;
                    case '&' -> OperationToken.AND;
                    case '~' -> OperationToken.NOT;
                    case '(' -> OperationToken.LPAREN;
                    case ')' -> OperationToken.RPAREN;
                    case 'p' -> VariableToken.P_VAR;
                    case 'q' -> VariableToken.Q_VAR;
                    case 'r' -> VariableToken.R_VAR;
                    case 's' -> VariableToken.S_VAR;

                    case '-' -> {
                        if (i < input.length() - 1 && input.charAt(i + 1) == '>') {
                            i++;
                            yield OperationToken.CONDITIONAL;
                        }
                        throw new IllegalArgumentException("Invalid input");
                    }

                    case '<' -> {
                        if (i < input.length() - 1 && input.charAt(i + 1) == '>') {
                            i++;
                            yield OperationToken.BICONDITIONAL;
                        }
                        throw new IllegalArgumentException("Invalid input");
                    }

                    default -> throw new IllegalArgumentException("Invalid input: unknown symbol");
                };

                tokens.add(token);
            }
        }

        return tokens;
    }
}
