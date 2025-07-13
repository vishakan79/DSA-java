import java.util.*;
public class print_divisors {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number");
        int n= sc.nextInt();
        Numbers(n);
    }
    public static void Numbers(int n){
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                System.out.println("the dividors is:"+i);
            }
        }
    }
}
