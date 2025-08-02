package Method_Overloading;
import test.*;
public class DemoInheritance10
{
    public static void main(String args[])
    {
//        Cclass1.m(1,2);
//        Cclass1.m(1,2,3);
//        Cclass1.m(12);
        Cclass1 ob = new Cclass1();
        ob.access(11,12,13,14,22.2F);
        DemoInheritance10.main(223.44F);
    }
    public static void main(float k)
    {
        System.out.println("====OverLoad main(k)====");
        System.out.println("The value K:"+k);
    }
}
