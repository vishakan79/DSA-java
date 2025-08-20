import java.util.*;
public class nearst_smallest_elemrnt {
    public static List<Integer> path(int[] arr)
    {
       Stack<Integer>  stack = new Stack<>();
       List<Integer> Nge = new ArrayList<>();
       int n=arr.length;
       for(int i=0;i<=n-1;i++)
       {
           while(!stack.isEmpty() && stack.peek() >=arr[i])
           {
               stack.pop();
           }
           if(stack.isEmpty())
           {
               Nge.add(-1);
           }
           else {
               Nge.add(stack.peek());
           }
           stack.push(arr[i]);

       }
       return Nge;
    }
    public static void main(String[] args) {
        int[] arr={5,7,9,6,7,4,5,1,3,7};
        List<Integer> list = path(arr);
        System.out.println(list);
    }
}
