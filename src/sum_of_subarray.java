public class sum_of_subarray {
    public static void main(String[] args) {
        int[] arr ={3,1,2,4};
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            int minimum = arr[i];
            for(int j=i;j<arr.length;j++)
            {
                minimum = Math.min(minimum,arr[j]);
                sum=sum+minimum;
            }
        }
        System.out.println(sum);
    }
}
