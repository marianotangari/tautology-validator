package parser.ast;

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
}
