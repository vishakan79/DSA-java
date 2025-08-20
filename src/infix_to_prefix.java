import java.util.*;
public class infix_to_prefix {

    private static int predence(char ch)
    {
        switch(ch)
        {
            case '+' :
            case '-' : return 1;
            case '*' :
            case '/' : return 2;
            case '^' : return 3;
        }
        return -1;
    }
    public static String prefix(String expression)
    {
        StringBuilder input = new StringBuilder(expression);
        input.reverse();
        for(int i=0;i<input.length();i++)
        {
            char ch =input.charAt(i);
            if(ch=='(')
            {
                input.setCharAt(i,')');
            }
            else if(ch==')')
            {
                input.setCharAt(i,'(');
            }
        }
        String postfix = infix_to_postfix(input.toString());

        return new StringBuilder(postfix).reverse().toString();
    }
    // step 2 :helper function for infix to postfix
    public static String infix_to_postfix(String expression)
    {
        Stack<Character> stack = new Stack<>();
        StringBuilder result = new StringBuilder();

        for(int i=0;i<expression.length();i++)
        {
            char ch =expression.charAt(i);
            // first can check the operends
            if(Character.isLetterOrDigit(ch))
            {
                result.append(ch);
            }
            //second it can open backet '('
            else if(ch=='(')
            {
                stack.push(ch);
            }
            //third it has been close backet ')'
            else if( ch==')')
            {
                while(!stack.isEmpty() && stack.peek()!='(')
                {
                    result.append(stack.pop());
                }
                if(!stack.empty() && stack.peek()=='(')
                {
                    stack.pop();
                }
            }
            else
            {
                while (!stack.isEmpty() &&
                        ((predence(stack.peek()) >predence(ch)) ||
                                (predence(stack.peek()) == predence(ch) && ch != '^')))
                {
                    result.append(stack.pop());
                }
                stack.push(ch);
            }
        }
        while(!stack.isEmpty())
        {
            result.append(stack.pop());
        }
        return result.toString();
    }
    public static void main(String[] args) {
        String str = "(a+b)*c-d+f";
        System.out.println("infix value:"+ str);
        System.out.println("prefix values :"+prefix(str));

    }
}
