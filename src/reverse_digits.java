import java.util.*;
public class reverse_digits {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(digits(n));
    }
    public static int digits(int n)
    {
        int rev=0;
        while(n>0)
        {
            int lastdigits= n%10;
            rev=(rev*10)+lastdigits;
            n=n/10;
        }
        return rev;
    }
}
