/**
 TTTK1143 PDPS - Tutorial 6 Stack
 Section B - Question 17
 Student Name: AFIQAH SYAMIMI BINTI MOHD SOUFI
 Student Number: A223510
 **/

import java.util.Scanner;
import java.util.Stack;

public class InfixPostfixConverter {

    public static int precedence(String operator) {
        if (operator.equals("*") || operator.equals("/"))
            return 2;
        else if (operator.equals("+") || operator.equals("-"))
            return 1;
        else
            return 0;
    }

    public static String infixToPostfix(String expression) {

        Stack<String> stack = new Stack<>();
        String postfix = "";

        Scanner input = new Scanner(expression);

        while (input.hasNext()) {

            String token = input.next();

            // If token is a number, add it to postfix
            if (Character.isDigit(token.charAt(0))) {
                postfix = postfix + token + " ";
            }

            // If token is (, push into stack
            else if (token.equals("(")) {
                stack.push(token);
            }

            // If token is ), pop until ( is found
            else if (token.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    postfix = postfix + stack.pop() + " ";
                }

                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }

            // If token is an operator
            else {
                while (!stack.isEmpty()
                        && !stack.peek().equals("(")
                        && precedence(stack.peek()) >= precedence(token)) {

                    postfix = postfix + stack.pop() + " ";
                }

                stack.push(token);
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {
            postfix = postfix + stack.pop() + " ";
        }

        return postfix;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter infix expression: ");
        String expression = input.nextLine();

        System.out.println("Postfix expression: "
                + infixToPostfix(expression));
    }
}

// Source: Copilot
