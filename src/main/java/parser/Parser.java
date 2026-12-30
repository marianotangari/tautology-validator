package parser;

import java.util.ListIterator;

import parser.ast.BinaryNode.AndNode;
import parser.ast.BinaryNode.BiconditionalNode;
import parser.ast.BinaryNode.ConditionalNode;
import parser.ast.BinaryNode.OrNode;
import parser.ast.Node;
import parser.ast.UnaryNode.NotNode;
import parser.ast.VariableNode;
import scanner.Token;
import static scanner.OperationToken.AND;
import static scanner.OperationToken.BICONDITIONAL;
import static scanner.OperationToken.CONDITIONAL;
import static scanner.OperationToken.LPAREN;
import static scanner.OperationToken.NOT;
import static scanner.OperationToken.OR;
import static scanner.OperationToken.RPAREN;
import static scanner.VariableToken.P_VAR;
import static scanner.VariableToken.Q_VAR;
import static scanner.VariableToken.R_VAR;
import static scanner.VariableToken.S_VAR;

// Recursive descendent parser.
public class Parser {

    private Parser() {}

    public static Node expression(ListIterator<Token> tokens) {

        if (!tokens.hasNext()) {
            throw new IllegalStateException("Syntax Error: Empty expression");
        }

        var ast = biconditional(tokens);

        if (tokens.hasNext()) {
            throw new IllegalStateException("Syntax Error: Unexpected end of input");
        }

        return ast;
    }

    private static Node biconditional(final ListIterator<Token> tokens) {

        final Node left = conditional(tokens);

        if (!tokens.hasNext()) {
            return left;
        }

        var token = tokens.next();

        if (token == BICONDITIONAL) {

            final Node right = biconditional(tokens);

            return new BiconditionalNode(left, right);

        }

        tokens.previous();

        return left;
    }

    private static Node conditional(final ListIterator<Token> tokens) {

        final Node left = or(tokens);

        if (!tokens.hasNext()) {
            return left;
        }

        var token = tokens.next();

        if (token == CONDITIONAL) {

            var right = conditional(tokens);

            return new ConditionalNode(left, right);

        }

        tokens.previous();

        return left;
    }

    private static Node or(final ListIterator<Token> tokens) {

        final Node left = and(tokens);

        if (!tokens.hasNext()) {
            return left;
        }

        var token = tokens.next();

        if (token == OR) {

            final Node right = or(tokens);

            return new OrNode(left, right);

        }

        tokens.previous();

        return left;
    }

    private static Node and(final ListIterator<Token> tokens) {

        final Node left = not(tokens);

        if (!tokens.hasNext()) {
            return left;
        }

        var token = tokens.next();

        if (token == AND) {

            final Node right = and(tokens);

            return new AndNode(left, right);

        }

        tokens.previous();

        return left;
    }

    private static Node not(final ListIterator<Token> tokens) {

        if (tokens.hasNext() && tokens.next() == NOT) {
            return new NotNode(not(tokens));
        }

        tokens.previous();

        return primary(tokens);
    }

    private static Node primary(final ListIterator<Token> tokens) {

        var token = tokens.next();

        return switch (token) {

            case P_VAR, Q_VAR, R_VAR, S_VAR -> new VariableNode(token);

            case LPAREN -> {

                if (!tokens.hasNext()) {
                    throw new IllegalStateException("Syntax Error: Unexpected end of input");
                }

                var node = biconditional(tokens);

                if (tokens.hasNext() && tokens.next() == RPAREN) {
                    yield node;
                }

                tokens.previous();

                throw new IllegalStateException(String.format("Syntax Error: Unexpected token '%s'", token));
            }

            default -> throw new IllegalStateException(String.format("Syntax Error: Unexpected token '%s'", token));
        };
    }
}
