public class PSub
{
    int a, b;
     PSub()
    {
        a = 22;
        b = 32;
    }
    void Diff()
    {
        int difference = a-b;
        System.out.println("Difference:"+difference);
    }

    public static void main (String [] args)
    {
        PSub obj = new PSub();
        obj.Diff();;

    }

}
