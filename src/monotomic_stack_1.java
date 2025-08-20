import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class monotomic_stack_1 {
    public static List<Integer> next_genertor(int[] arr)
    {
       List<Integer> ng = new ArrayList<>() ;
       Stack<Integer> stack = new Stack<>();
       for(int i=arr.length-1;i>=0;i--)
       {
          while(!stack.empty() && stack.peek()<=arr[i])
          {
              stack.pop();
          }
          if(stack.empty()) ng.add(-1);
          else ng.add(stack.peek());
          stack.push(arr[i]);
       }
       Collections.reverse(ng);
       return ng;
    }
    public static void main(String[] args) {
        int[] arr={4,12,5,3,1,2,5,3,1,2,4,6};
        List<Integer> list=next_genertor(arr);
        System.out.println(list);
    }
}
