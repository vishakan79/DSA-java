import java.util.*;
public class prefix_to_postfix {
    public static String conversion(String str )
    {
        Stack<String> stack = new Stack<>();
        for(int i=str.length()-1;i>=0;i--)
        {
            char ch = str.charAt(i);
            if(Character.isLetterOrDigit(ch))
            {
                stack.push(String.valueOf(ch));
            }
            else {
                String op1 = stack.pop();
                String op2 = stack.pop();
                String convert =op1+op2+ch;
                stack.push(convert);
            }
        }
        return stack.pop();
    }
    public static void main(String[] args) {
        String str = "/-AB*+DEF";
        System.out.println("prefix :"+ str);
        System.out.println("postfix :"+ conversion(str));
    }
}
