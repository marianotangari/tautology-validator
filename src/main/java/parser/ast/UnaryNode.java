package parser.ast;

import scanner.Token;

public class UnaryNode implements Node {

    private final Node child;

    public UnaryNode(Node child) {
        this.child = child;
    }

    public Node getChild() {
        return child;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" + child.toString() + ")";
    }

    public static class NotNode extends UnaryNode {

        public NotNode(final Node child) {
            super(child);
        }
    }
    public static class VariableNode implements Node {

        private final Token variable;

        @Override
        public String toString() {
            return getClass().getSimpleName() + "(" + variable.toString() + ")";
        }

        public VariableNode(Token variable) {
            this.variable = variable;
        }

        public Token getVariable() {
            return variable;
        }
    }
}
