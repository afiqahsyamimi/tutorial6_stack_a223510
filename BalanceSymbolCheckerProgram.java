/**
 TTTK1143 PDPS - Tutorial 6 Stack
 Section B - Question 19
 Student Name: AFIQAH SYAMIMI BINTI MOHD SOUFI
 Student Number: A223510
 **/

import java.util.Scanner;
import java.util.Stack;

public class BalanceSymbolCheckerProgram {

    public static boolean isBalanced(String expression) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {

            char ch = expression.charAt(i);

            // Push opening symbols into stack
            if (ch == '(' || ch == '[') {
                stack.push(ch);
            }

            // Check closing symbols
            else if (ch == ')' || ch == ']') {

                // No opening symbol to match
                if (stack.isEmpty()) {
                    return false;
                }

                char open = stack.pop();

                // Check whether symbols match
                if ((ch == ')' && open != '(') ||
                    (ch == ']' && open != '[')) {
                    return false;
                }
            }
        }

        // Stack must be empty if all symbols are balanced
        return stack.isEmpty();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter expression: ");
        String expression = input.nextLine();

        // Check for end-of-string symbol
        if (!expression.trim().endsWith(";")) {
            System.out.println(
                "ERROR: no END OF STRING in the expression"
            );
        }
        else if (isBalanced(expression)) {
            System.out.println("Balance");
        }
        else {
            System.out.println("Unbalance");
        }
    }
}

// Source: Copilot