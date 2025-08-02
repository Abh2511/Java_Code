package SingleTon;

public class Display1
{
    private static Display1 ob = null;
    private Display1()
    {

    }
    static
    {
        ob = new Display1();
    }
    public Display1 getRef()
    {
        return ob;
    }
    public void dis(int x)
    {
        System.out.println("====Instance dis(x)====");
        System.out.println("The value of x:"+x);
    }

 }
