package I_H_R_C_E;
class XY
{
    static void display()
    {
        System.out.println("Parent Display()");
    }
}
class YS extends XY
{
   static void display()
   {
       System.out.println("Child Display()");
   }
}

public class Test
{
    public static void main(String args[])
    {
        XY obj = new XY();
        obj.display();

    }
}
