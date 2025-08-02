package INTERFACE;

public class SmallerValue implements IComperable
{
    public int compareTo(int x ,int y)
    {
        if(x<y) return x;
        else return y;
    }

}
