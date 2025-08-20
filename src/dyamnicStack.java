public class dyamnicStack extends customStack {
    public dyamnicStack(int size)
    {
        super(size);
    }
    public dyamnicStack()
    {
        super();
    }

    @Override
    public boolean push(int item)
    {
        if(this.isempty())
        {
            int[] temp = new int[2*data.length];
            for(int i=0;i< data.length;i++)
            {
                temp[i]= data[i];
            }
            data = temp;
        }
        return super.push(item);
    }


}
