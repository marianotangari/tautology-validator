# TautologyValidator

This application evaluates expressions of propositional logic and verifies whether they are tautologies.

The application consists of three tiers:

1. A scanner ("Tokenizer") which reads and converts the input string into a list of tokens. 
2. A parser, which builds an AST (Abstract Syntax Tree) from the list of tokens. 
3. A validator, which evaluates the proposition by recursively traversing the AST and testing every possible truth assignment of its propositional variables.
