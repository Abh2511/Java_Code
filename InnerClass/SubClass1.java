package InnerClass;

public class SubClass1
{
    public int a =10;
    public static int b=20;
    public void m1()
    {
        System.out.println("===OuterClass m1()====");
        System.out.println("The value of a:"+a);
        System.out.println("The value of b:"+b);
    } // outer class method
    public class SubClass2
    {
        public int x=100;
        public static int y =200;
        public void m2()
        {
            System.out.println("****Inner Class Instance m2()====");
            System.out.println("The value of x:"+x);
            System.out.println("The value of y:"+y);
            System.out.println("The value of a:"+a);
            System.out.println("The value of b:"+b);
        }
        public void m22()
        {
            System.out.println("****Inner Class Instance m22()====");
            System.out.println("The value of x:"+x);
            System.out.println("The value of y:"+y);
            System.out.println("The value of a:"+a);
            System.out.println("The value of b:"+b);
        }
    } // Instance member Inner Class.
} // OuterClass
