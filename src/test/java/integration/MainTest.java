package integration;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import parser.Parser;
import scanner.Tokenizer;
import validator.Validator;

public class MainTest {

    @Test
    public void testValidTautologies() {

        List<String> tautologies = List.of(
            "p | ~p",
            "p -> p",
            "p <> p",
            "~~p <> p",
            "(p & q) -> p",
            "p -> (p | q)",
            "(p & q) <> (q & p)",
            "(p | q) <> (q | p)",
            "(p -> q) <> (~q -> ~p)",
            "(p -> q) <> (~p | q)",
            "(p & (q | r)) <> ((p & q) | (p & r))",
            "(p | (q & r)) <> ((p | q) & (p | r))",
            "((p -> q) & p) -> q",
            "(p <> q) <> (~p <> ~q)",
            "((p -> q) & (q -> r)) -> (p -> r)",
            "(p -> q) <> (~q -> ~p)",
            "((p | q) & (~p | r)) -> (q | r)",
            "((p -> q) & (r -> s)) -> ((p & r) -> (q & s))",
            "((p <> q) & (q <> r)) -> (p <> r)",
            "((p | q) -> r) <> ((p -> r) & (q -> r))",
            "(((p -> q) & (q -> r)) -> (p -> r)) & ((p | q) <> ~(~p & ~q))"
        );

        for (String tautology : tautologies) {
            var res = mainFlow(tautology);

            assertTrue(res, "Assertion failed with proposition: " + tautology);
        }
    }

    @Test
    public void testNonTautologicalPropositions() {

        List<String> contingencies = List.of(
            "p",
            "~p",
            "p & q",
            "p | q",
            "p -> q",
            "p <> q",
            "p & ~q",
            "p | ~q",
            "(p & q) | r",
            "(p | q) & r",
            "(p -> q) & r",
            "(p <> q) | r",
            "(p & q) -> r",
            "p -> (q & r)",
            "(p | q) -> r",
            "(p -> q) & (q -> r)",
            "(p <> q) & (q | r)",
            "((p -> q) & r) | s",
            "(p & (q | r)) -> s",
            "((p <> q) -> r) & (s | ~p)"
        );

        for (String contingency : contingencies) {

            var res = mainFlow(contingency);

            assertFalse(res, "Assertion failed with proposition: " + contingency);
        }
    }

    @Test
    public void testSyntaxErrors() {
        List<String> invalidSyntaxExpressions = List.of(
            "",
            "p &",
            "| p",
            "p ->",
            "-> p",
            "p <>",
            "p && q",
            "p || q",
            "p & | q",
            "p -> <> q",
            "(p & q",
            "p & q)",
            "((p | q)",
            "p q",
            "p & & q",
            "p -> -> q",
            "~",
            "~~",
            "(p | )",
            "("
        );

        List<String> invalidTokenExpressions = List.of(
            "p + q",
            "p => q",
            "x",
            "p < q"
        );

        for (String exp : invalidSyntaxExpressions) {
            Assertions.assertThrows(IllegalStateException.class, () -> mainFlow(exp), "Assertion failed with proposition: " + exp);
        }

        for (String exp : invalidTokenExpressions) {
            Assertions.assertThrows(IllegalArgumentException.class, () -> mainFlow(exp), "Assertion failed with proposition: " + exp);
        }
    }

    private boolean mainFlow(String input) {

        final var tokens = Tokenizer.scan(input);
        final var root = Parser.expression(tokens.listIterator());

        return Validator.validate(root);
    }
}
