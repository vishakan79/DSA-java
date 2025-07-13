import java.util.*;
public class gfg_countdigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(digit(n));
    }
    public static int digit(int n)
    {
        int num=n;
        int count=0;
        while(n>0)
        {
            int rem=n%10;
            if(rem!=0 && num%rem==0)
            {
                count++;
            }
            n=n/10;
        }
        return count;
    }
}
