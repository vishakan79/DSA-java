import java.util.*;
public class postfix_to_prefix {

    public static String conversion(String str)
    {
       Stack<String> stack = new Stack<>();
       for(int i =0;i<str.length();i++)
       {
           char ch =str.charAt(i);
           if(Character.isLetterOrDigit(ch))
           {
               stack.push(String.valueOf(ch));
           }
           else {
               String op1 = stack.pop();
               String op2 =stack.pop();
               String convert = ch+op2+op1;
               stack.push(convert);
           }
       }
       return stack.pop();
    }
    public static void main(String[] args) {
        String str = "AB-DE+F*/";
        System.out.println("postfix :"+str);
        System.out.println("prefix :"+conversion(str));

    }
}
