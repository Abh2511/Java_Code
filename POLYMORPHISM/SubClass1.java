package POLYMORPHISM;
public class SubClass1
{
    private class SubClass2
    {
        public void m2(int x)
        {
            System.out.println("===InnerClass m2(x)====");
            System.out.println("The Value of x="+x);
        }
    } // Instance memeber InnerClass
    public void access(int x)
    {
        SubClass2 ob2 = new SubClass2();
        ob2.m2(123);
    } // OuterClass NonPrivate Method.
} // Outer Class
