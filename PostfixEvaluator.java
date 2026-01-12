/**
 * This class provides functionality to evaluate arithmetic expressions
 * written in postfix notation.
 * 
 * Example usage:
 * PostfixEvaluator evaluator = new PostfixEvaluator(stack); // instantiates a PostfixEvaluator object
 * evaluator.evaluate("10 2 6 * +");        // returns 22
 * evaluator.evaluate("100 2 12 + *");      // returns 1400
 * evaluator.evaluate("50 5 3 2 + * +");    // returns 75
 * 
 * @author Tianna Balkam
 * @version 1.1
 * @since fall 2025
 */
public class PostfixEvaluator {
    private StackADT stack;
    String[] tokens;
    int result;

    /**
     * Constructs a PostfixEvaluator object with a specified stack.
     * 
     * @param stack the stack used to store operands
     */
    public PostfixEvaluator(StackADT stack){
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
     * Applies a given {@code operator} to two integers.
     * 
     * @param a the first integer
     * @param b the second integer
     * @param operator a string representing the operator to apply (+, -, *, /)
     * @return the result of the arithmetic operation as an integer
     * @throws IllegalArgumentException if the given {@code operator} is not supported
     */
    public static int applyOperator(int a, int b, String operator){
        if(operator.equals("+")){
            return a + b;
        }
        if(operator.equals("-")){
            return a - b;
        }
        if(operator.equals("*")){
            return a * b;
        }
        if(operator.equals("/")){
            return a / b;
        }
        throw new IllegalArgumentException("Invalid operator");
    }

    /**
     * Evaluates a {@code postfix} expression and returns the integer result.
     * 
     * The {@code postfix} expression is split into tokens and evaluated from left to right 
     * using a stack to perform calculations.
     * 
     * @param postfix the postfix expression to be evaluated
     * @return the integer result of the evaluated {@code postfix} expression
     */
    public int evaluate(String postfix){
        // split postfix string into array of substrings separated by single spaces so that
        // multi-digit numbers can be treated as single operands
        tokens = postfix.split(" ");
        // scan the postfix string from left to right
        for(String token : tokens){
            // if the token is an operand, push it onto stack
            if(isOperand(token)){
                stack.push(token);
            }
            // if the token is an operator, pop the top two operands from the stack,
            // apply the operator, and push the result back onto the stack
            else if(isOperator(token)){
                int operand1 = Integer.parseInt(stack.pop());
                int operand2 = Integer.parseInt(stack.pop());
                result = applyOperator(operand2, operand1, token);
                stack.push(String.valueOf(result));
            }
        }
        // at the end of the expression, the one element contained in the stack is the result
        return Integer.parseInt(stack.pop());
    }

}
