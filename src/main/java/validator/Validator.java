package validator;

import java.util.ArrayList;
import java.util.List;

import parser.ast.BinaryNode;
import parser.ast.BinaryNode.AndNode;
import parser.ast.BinaryNode.BiconditionalNode;
import parser.ast.BinaryNode.ConditionalNode;
import parser.ast.BinaryNode.OrNode;
import parser.ast.Node;
import parser.ast.UnaryNode;
import parser.ast.UnaryNode.NotNode;
import parser.ast.VariableNode;
import static scanner.VariableToken.P_VAR;
import static scanner.VariableToken.Q_VAR;
import static scanner.VariableToken.R_VAR;
import static scanner.VariableToken.S_VAR;

public class Validator {

    private Validator() {}

    public static boolean validate(Node root) {

        // Fixed list, each element represents the truth values of the four valid propositional variables (p, q, r, s)
        List<Boolean> values = new ArrayList<>(List.of(false, false, false, false));

        return validate(root, values, 0);
    }

    private static boolean validate(Node root, List<Boolean> values, int k) {

        if (!traverseAst(root, values)) {
            return false;
        }

        for (int i = k; i < values.size(); i++) {

            values.set(i, true);

            if (!validate(root, values, i + 1)) {
                return false;
            }

            values.set(i, false);
        }

        return true;
    }

    public static boolean traverseAst(Node root, List<Boolean> values) {

        if (root != null) {
            switch (root) {
                case BinaryNode binaryNode -> {
                    var left = traverseAst(binaryNode.getLeft(), values);
                    var right = traverseAst(binaryNode.getRight(), values);

                    return evaluate(root, left, right);
                }
                case UnaryNode unaryNode -> {
                    var child = traverseAst(unaryNode.getChild(), values);

                    return evaluate(root, child);
                }
                case VariableNode variableNode -> {
                    return switch (variableNode.getVariable()) {
                        case P_VAR ->  values.get(0);
                        case Q_VAR ->  values.get(1);
                        case R_VAR ->  values.get(2);
                        case S_VAR ->  values.get(3);
                        default -> false;
                    };
                }
                default -> throw new IllegalStateException("Unexpected node type: " + root);
            }
        }

        return false;
    }

    private static boolean evaluate(Node root, boolean left, boolean right) {
        return switch (root) {
            case BiconditionalNode _ -> left == right;
            case ConditionalNode _ -> !(left && !right);
            case OrNode _ -> left || right;
            case AndNode _ -> left && right;
            default -> throw new IllegalStateException("Unexpected node type: " + root);
        };
    }

    private static boolean evaluate(Node root, boolean childVal) {
         if (root instanceof NotNode) {
             return !childVal;
         }

         throw new IllegalStateException("Unexpected node type: " + root);
    }
}
