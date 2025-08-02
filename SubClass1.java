public class SubClass1
{
         public int a=10;
         public static int b = 20;
         public void m1()
         {
             class SubClass2
             {
                 public void m2()
                 {
                     System.out.println("****Instance m2()****");
                     System.out.println("a:"+a);
                     System.out.println("b:"+b);
                 }
                 public static void m22()
                 {
                     System.out.println("****Static m22()****");

                 }
                 public static void m11()
                 {
                     class SubClass22
                     {
                         public void m3()
                         {
                             // System.out.println("a:"+a);
                             System.out.println("b:"+b);

                         }

                     }

                 }//Local member InnerClass(static member InnerClass)
             }// OuterClass Static Method
         }//OuterClass.
}
