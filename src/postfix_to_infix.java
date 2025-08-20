import java.util.*;
public class postfix_to_infix {

    public static String conversion(String str)
    {
        Stack<String> stack = new Stack<>();
        for(int i=0;i<str.length();i++)
        {
            char ch =str.charAt(i);
            if(Character.isLetterOrDigit(ch))
            {
                stack.push(String.valueOf(ch));
            }
            else {
                String op1 = stack.pop();
                String op2 = stack.pop();
                String convert = "("+op2+ch+op1+")";
                stack.push(convert);
            }
        }
        return stack.pop();
    }
    public static void main(String[] args) {
        String str ="AB-DE+f*/";
        System.out.println("postfix :" + str);
        System.out.println("infix :"+ conversion(str));

    }
}
