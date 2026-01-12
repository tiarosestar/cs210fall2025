/**
 * This class provides functionality to convert arithmetic expressions
 * from infix notation to postfix.
 * 
 * Example usage:
 * InfixConverter converter = new InfixConverter(stack); // instantiates an InfixConverter object
 * converter.toPostfix("10 + 2 * 6");               // returns "10 2 6 * +"
 * converter.toPostfix("100 * ( 2 + 12 )");         // returns "100 2 12 + *"
 * converter.toPostfix("50 + ( 5 * ( 3 + 2 ) )");   //returns "50 5 3 2 + * +"
 * 
 * @author Tianna Balkam
 * @version 1.1
 * @since fall 2025
 */
public class InfixConverter {
    private StackADT stack;
    String[] tokens; 
    String postfix;

    /**
     * Constructs an InfixConverter object with a specified stack.
     * 
     * @param stack the stack used to store operators during the conversion process
     */
    public InfixConverter(StackADT stack){
        this.stack = stack;
    }

    /**
     * Checks if a given string {@code symbol} is a valid arithmetic operator (+, -, *,/).
     * 
     * @param symbol the string to check
     * @return {@code true} if {@code symbol} is one of the four basic arithmetic operators; {@code false} otherwise
     */
    public static boolean isOperator(String symbol){
        return symbol.equals("+") || symbol.equals("-") 
        || symbol.equals("*") || symbol.equals("/");
    }

    /**
     * Checks if a given string {@code symbol} represents an operand (a number).
     * 
     * @param symbol the string to check
     * @return {@code true} if the first character of {@code symbol} is a digit; {@code false} otherwise
     */
    public static boolean isOperand(String symbol){
        return Character.isDigit(symbol.charAt(0));
    }

    /**
     * Returns the precedence level of a given arithmetic {@code operator}.
     * 
     * The multiplication and division operators have a higher precedence than 
     * the addition and subtraction operators.
     * 
     * @param operator the arithmetic operator as a string
     * 
     * @return an integer representing the precedence level
     */
    public static int precedence(String operator){
        if(operator.equals("*") || operator.equals("/")){
            return 2;
        }
        if(operator.equals("+") || operator.equals("-")){
            return 1;
        }
        return 0;
    }

    /**
     * Converts an {@code infix} expression to its equivalent postfix expression.
     * 
     * The {@code infix} expression is provided as a string in which all symbols 
     * (operands, operators, and parentheses) are separated by single spaces.
     * 
     * @param infix the infix expression to be converted
     * @return the converted {@code postfix} expression
     */
    public String toPostfix(String infix){
        postfix = "";
        // split infix string into array of substrings separated by single spaces so that
        // multi-digit numbers can be treated as single operands
        tokens = infix.split(" ");
        // scan the infix string from left to right
        for(String symbol : tokens){
            // if symbol scanned is an operand, immediately append it to postfix string
            if(isOperand(symbol)){
                postfix += symbol + " ";
            }
            // when left parenthesis is seen, push it onto stack
            else if(symbol.equals("(")){
                stack.push(symbol);
            }
            // if symbol scanned is an operator, while the top of the stack is an operator with 
            // higher or equal precedence than the current operator, pop it and append to postfix string
            else if(isOperator(symbol)){
                while(!stack.isEmpty() && precedence(stack.peek()) >= precedence(symbol)){
                    postfix += stack.pop() + " ";
                }
                // push current operator onto the stack
                stack.push(symbol);
            }
            // when right parenthesis is seen, pop all operators from the stack and append to
            // postfix string until the most recently scanned left parenthesis is reached 
            else if(symbol.equals(")")){
                while(!stack.peek().equals("(")){
                    postfix += stack.pop() + " ";
                }
                // pop and discard left parenthesis from the stack
                stack.pop();
            }

        }
        // pop any remaining operators in the stack and append to postfix string
        while(!stack.isEmpty()){
            postfix += stack.pop() + " ";
        }
        
        return postfix.trim();
    }

}
