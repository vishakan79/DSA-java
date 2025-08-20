import java.util.Stack;
import java.util.*;

public class infix_to_postfix {
    private static int procedence(char ch)
    {
        switch(ch)
        {
            case '+':
            case '-': return 1;
            case '*' :
            case '/'  : return 2;
            case '^' : return 3;
        }
        return -1;
    }
    public static String postfix(String expression)
    {
        Stack<Character> stack = new Stack<>();
        StringBuilder result = new StringBuilder();

        for(int i=0;i< expression.length();i++)
        {
            char ch = expression.charAt(i);

            //letter or digit can push on the result
            if(Character.isLetterOrDigit(ch))
            {
                result.append(ch); // it can add the values on string builder
            }

            // open backet '{'
            else if(ch =='(')
            {
                stack.push(ch);
            }

            // close backet ')'
            else if(ch==')')
            {
                while(!stack.empty() && stack.peek()!='(')
                {
                    result.append(stack.pop());
                }
                if(!stack.empty() && stack.peek()=='(')
                {
                    stack.pop();
                }
                else {
                    return "in valid expression";
                }
            }
            // it is opertor
            else {
                while(!stack.empty() && procedence(stack.peek()) >= procedence(ch))
                {
                    result.append(stack.pop());
                }
                stack.push(ch);
            }
        }
        // pop all the values
        while(!stack.empty())
        {
            if(stack.peek()=='(') return  "invalid expression";
            result.append(stack.pop());
        }
        return result.toString();

    }
    public static void main(String[] args) {
       String str ="a+b*(c^d-e)";
        System.out.println("infix expression :"+ str);
        System.out.println("postfix expression :" +  postfix(str));
    }
}
