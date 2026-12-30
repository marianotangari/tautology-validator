import parser.Parser;
import scanner.Tokenizer;
import validator.Validator;

void main() {

    final String banner = """
        
        		Welcome to TautologyValidator!\s
        
        		Symbols:\s
        
        		'|': 				Logical OR\s
        		'&': 				Logical AND\s
        		'~': 				Logical NOT\s
        		'->': 				Logical conditional\s
        		'<>':				Logical biconditional\s
        		'(': 				Left parentheses\s
        		')': 				Right parentheses\s
        		'p','q','r','s': 	Propositional variables
        \t""";

    IO.println(banner);

    while (true) {

        IO.print("Enter your proposition: ");

        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        try {

            final var tokens = Tokenizer.scan(input);

            final var root = Parser.expression(tokens.listIterator());

            boolean isTautology = Validator.validate(root);

            if (isTautology) {
                IO.println("Tautology");
            } else {
                IO.println("Not Tautology");
            }
        } catch (IllegalArgumentException | IllegalStateException e) {

            IO.println("Syntax Error, please try again");
        }
    }
}
