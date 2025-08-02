package inheritance;
import test.*;
public class DemoInheritance1
{
    public static void main(String [] args)
    {
        CClass ob = new CClass();
        ob.m1();//PClass_method_call
        ob.m2();// CClass_method_call
    }
}
