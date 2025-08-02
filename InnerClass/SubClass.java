 package InnerClass;

public class SubClass {
    public int a=10;
    public static int b=20;
    public void m1()
    {
        System.out.println("====OuterClass m1() =====");
        System.out.println("The value a:"+a);
        System.out.println("The value b:"+b);
    } // outer Class
    public static class SubClass2
    {
           public int x =100;
           public static int y =200;
           public void m2()
           {
               System.out.println("===This is InnerClass Instance m2()====");
               System.out.println("The value of x:"+x);
               System.out.println("The value of y:"+y);
              // System.out.println("The value a :" +a);
               System.out.println("The value b:" +b);
           }
           public static void m22()
           {
               System.out.println("===This is InnerClass Instance m2()====");
              // System.out.println("The value of x:"+x);
               System.out.println("The value of y:"+y);
                // System.out.println("The value a :" +a);
               System.out.println("The value b:" +b);
           }
    }
}
