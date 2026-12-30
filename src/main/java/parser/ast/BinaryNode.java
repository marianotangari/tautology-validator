package parser.ast;

public class BinaryNode implements Node {

    private final Node left;
    private final Node right;

    public BinaryNode(Node left, Node right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" + left.toString() + ", " + right.toString() + ")";
    }

    public Node getLeft() {
        return left;
    }

    public Node getRight() {
        return right;
    }

    public static class BiconditionalNode extends BinaryNode {

        public BiconditionalNode(final Node left, final Node right) {
            super(left, right);
        }
    }
    public static class ConditionalNode extends BinaryNode {

        public ConditionalNode(final Node left, final Node right) {
            super(left, right);
        }
    }
    public static class OrNode extends BinaryNode {

        public OrNode(final Node left, final Node right) {
            super(left, right);
        }
    }
    public static class AndNode extends BinaryNode {

        public AndNode(final Node left, final Node right) {
            super(left, right);
        }
    }
}
