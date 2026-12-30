package parser.ast;

import scanner.Token;

public class VariableNode implements Node {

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
