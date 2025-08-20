public class circleQuece {
    private int  front =0;
    private int end=0;
    private int size=0;

    private static int[] data;
    private static final int max_size =10;
    circleQuece()
    {
        this(max_size);
    }
    circleQuece(int size)
    {
        this.data = new int[size];
    }


    public boolean isfully()
    {
        return size ==data.length;
    }
    public  boolean isEmpty()
    {
        return size==0;
    }
    public boolean  insert(int item)
    {
        if(isfully())
        {
            return false;
        }
        data[end++]=item;
        end= end % data.length;
        return true;
    }
    public int removed() throws Exception
    {
        if(isEmpty())
        {
            throw new Error("it cannot have the value");
        }
        int removed = data[front++];
        front =front % data.length;
        size--;
        return removed;
    }
    public int font()
    {
        if(isEmpty())
        {
            throw new Error("it has the no value");
        }
        return data[front];
    }
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("EMPTY !");
            return;
        }
        int i=front;
        do {
            System.out.println(data[i]);
            i++;
            i=i%data.length;
        }while(i!=end);
    }

}
