package Local_Member_Inner_Class;

public class DemoInnerClass3
{
    public static void main(String args[])
    {
        SubClass1 ob = new SubClass1();
        ob.m1(); /// OuterClass Instance Method.
        SubClass1.m11(); // OuterClass static method.
    }
}
