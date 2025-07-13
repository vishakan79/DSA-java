import java.util.*;
public class countdight {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n= sc.nextInt();
        digit(n);
    }
    public static void digit(int n)
    {
        int count=0;
        while(n>0)
        {
           count++;
           n=n/10;
        }
        System.out.println(count);
    }
}
