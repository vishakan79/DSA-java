import java.util.*;
public class evolutionnumber {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        digit(n);
    }
    public static void digit(int n)
    {
        int rem=0;
        while(n>0)
        {
            rem=n%10;
            System.out.println(rem);
            n=n/10;
        }
    }
}
