import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {

    public static int evaluatePostfix(String expression) {

        Stack<Integer> stack = new Stack<>();
        Scanner input = new Scanner(expression);

        while (input.hasNext()) {

            if (input.hasNextInt()) {
                // Operand: push into stack
                stack.push(input.nextInt());
            }

            else {
                String operator = input.next();

                // Stop when semicolon is found
                if (operator.equals(";")) {
                    break;
                }

                // Pop two operands
                int operand2 = stack.pop();
                int operand1 = stack.pop();

                // Perform the operation
                if (operator.equals("+")) {
                    stack.push(operand1 + operand2);
                }
                else if (operator.equals("-")) {
                    stack.push(operand1 - operand2);
                }
                else if (operator.equals("*")) {
                    stack.push(operand1 * operand2);
                }
                else if (operator.equals("/")) {
                    stack.push(operand1 / operand2);
                }
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter postfix expression: ");
        String expression = input.nextLine();

        // Check whether the expression ends with semicolon
        if (!expression.trim().endsWith(";")) {
            System.out.println(
                "ERROR: no END OF STRING in the expression"
            );
        }
        else {
            int result = evaluatePostfix(expression);
            System.out.println(result);
        }
    }
}

// Source: Copilot