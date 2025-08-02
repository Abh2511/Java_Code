package INTERFACE;

public class GreaterValue implements IComperable
{
    public int compareTo(int x ,int y)
    {
        if(x>y) return x;
        else return y;
    }

}
