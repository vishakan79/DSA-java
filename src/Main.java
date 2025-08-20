//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        /*customStack stack = new customStack(5);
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

         */
        customQuece quece =new customQuece();
        quece.insert(20);
        quece.insert(30);
        quece.insert(40);
        quece.insert(60);
        quece.insert(110);
        quece.display();
        quece.remove();
        quece.display();


    }
}