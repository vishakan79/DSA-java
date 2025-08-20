public class customQuece {
    private static int[] data;
    private static final int max_size =10;
    static int end=0;
    customQuece()
    {
        this(max_size);
    }
    customQuece(int size)
    {
        this.data = new int[size];
    }


    public boolean isfully()
    {
        return end ==data.length;
    }
    public  boolean isEmpty()
    {
        return end==0;
    }
    public  boolean insert(int item)
    {
        if(isfully())
        {
           return false;
        }
        data[end++] = item;
        return true;
    }
    public int remove() throws Exception {
        if(isEmpty())
        {
            throw new Error ("the array will be empty");
        }
        int removed = data[0];
        // it can shift the value
        for(int i=1;i< end;i++)
        {
            data[i-1]=data[i];
        }
        return removed;
    }
    public int front() throws Exception
    {
        if(isEmpty())
        {
            throw new Error ("this array can be empty");
        }
        return data[0];
    }
    public static void display()
    {
        for(int i=0;i<end;i++)
        {
            System.out.print(data[i]+" ");
        }
        System.out.print("END");
    }
}
