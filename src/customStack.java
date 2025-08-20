public class customStack {
    public int[] data;
    private static final int max_size=10;
    int ptr =-1;
    public customStack()
    {
        this(max_size);
    }
    public customStack(int size)
    {
        this.data = new int[max_size];
    }
    public boolean push(int item)
    {
        if(isfull(item))
        {
            System.out.println("stack is full");
            return false;
        }
        ptr++;
        data[ptr]=item;
        return true;
    }
    public boolean isempty()
    {
       return ptr==-1;
    }
    public int pop()throws Exception
    {
        if(isempty())
        {
            throw new Exception("this stack not have have item");
        }
        return data[ptr--];
    }
    public int peek() throws Exception
    {
        if(isempty())
        {
            throw new Exception("this stack is empty cannot identy the last input first output");
        }
        return data[ptr];
    }

    public  boolean isfull(int item) {
        return data.length-1 == item;
    }
}
