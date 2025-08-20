import java.util.*;
public class inbuiltexample {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(20);
        stack.push(40);
        stack.push(50);
        stack.push(60);
        stack.push(70);

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

        Queue<Integer> quece = new LinkedList<>();
        quece.add(40);
        quece.add(20);
        quece.add(60);
        quece.add(80);
        System.out.println("this the method of value:");
        System.out.println(quece.peek());
        System.out.println(quece.remove());
    }
}
