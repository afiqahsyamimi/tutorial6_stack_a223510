import java.util.Scanner;
import java.util.Stack;

public class BalancedSymbolChecker
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter expression: ");
        String expression = input.nextLine();

        Stack<Character> stack = new Stack<>();

        boolean balanced = true;

        for(int i = 0; i < expression.length(); i++)
        {
            char ch = expression.charAt(i);

            if(ch == '(' || ch == '[' || ch == '{')
            {
                stack.push(ch);
            }
            else if(ch == ')' || ch == ']' || ch == '}')
            {
                if(stack.isEmpty())
                {
                    balanced = false;
                    break;
                }

                char top = stack.pop();

                if((ch == ')' && top != '(') ||
                   (ch == ']' && top != '[') ||
                   (ch == '}' && top != '{'))
                {
                    balanced = false;
                    break;
                }
            }
        }

        if(!stack.isEmpty())
        {
            balanced = false;
        }

        if(balanced)
        {
            System.out.println("Balanced");
        }
        else
        {
            System.out.println("Not Balanced");
        }
    }
}