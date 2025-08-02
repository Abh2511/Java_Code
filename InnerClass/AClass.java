package InnerClass;

public abstract class AClass
{
    public static class SUbClass3
    {
        public void m3(int b)
        {
            System.out.println("=====m3(b)====");
            System.out.println("The Value of b:"+b);
        }
    } // Static member InnerClass
    public class SubClass3
    {
        public void m33(int c)
        {
            System.out.println("====m33(c)====");
            System.out.println("The value c:"+c);
        }
    } //Instance member InnerClass
} // OuterClass
