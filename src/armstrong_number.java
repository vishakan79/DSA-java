import java.util.*;
public class armstrong_number {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(Check_Number(n));
    }
    public static boolean  Check_Number(int n)
    {
       int orignalnum=n;
       double sum=0;
       int count=0;
       int temp=n;
       while(temp>0)
       {
           count++;
           temp=temp/10;
       }
       temp=n;
       while(temp>0)
       {
           int lastDight=temp%10;
           sum=sum+Math.pow(lastDight,count);
           temp=temp/10;
       }
       int value=(int) sum;
       if(orignalnum==sum)
       {
           return true;
       }
       else {
           return false;
       }
    }
}
