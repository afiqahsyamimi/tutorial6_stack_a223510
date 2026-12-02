/**
 TTTK1143 PDPS - Tutorial 6 Stack
 Section B - Question 20
 Student Name: AFIQAH SYAMIMI BINTI MOHD SOUFI
 Student Number: A223510
 **/

import java.util.Scanner;
import java.util.Stack;

public class BalanceHTMLTags {

    public static boolean isBalanced(String html) {

        Stack<String> stack = new Stack<>();
        Scanner input = new Scanner(html);

        while (input.hasNext()) {

            String token = input.next();

            // Push opening tags into the stack
            if (token.equals("<p>") ||
                token.equals("<b>") ||
                token.equals("<i>") ||
                token.equals("<u>")) {

                stack.push(token);
            }

            // Check closing tags
            else if (token.equals("</p>") ||
                     token.equals("</b>") ||
                     token.equals("</i>") ||
                     token.equals("</u>")) {

                // No opening tag to match
                if (stack.isEmpty()) {
                    return false;
                }

                String openTag = stack.pop();

                // Check whether the tags match
                if ((token.equals("</p>") && !openTag.equals("<p>")) ||
                    (token.equals("</b>") && !openTag.equals("<b>")) ||
                    (token.equals("</i>") && !openTag.equals("<i>")) ||
                    (token.equals("</u>") && !openTag.equals("<u>"))) {

                    return false;
                }
            }
        }

        // All opening tags should have been matched
        return stack.isEmpty();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter HTML text:");
        String html = input.nextLine();

        if (isBalanced(html)) {
            System.out.println("Balance");
        }
        else {
            System.out.println("Not balance");
        }
    }
}

// Source: Copilot
