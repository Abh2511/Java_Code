public class SubClass
{
    public static int k = 200;
    static
    {
        System.out.println("***OuterClass static block****");
        System.out.println("The value of k:"+k);
    }
    public static class SubClass2
    {
        public int a,b;
        public SubClass2(int a , int b)
        {
            this.a=a;
            this.b =b;
        }

        static
        {
            System.out.println("***OuterClass static block****");
            System.out.println("The value of k:"+k);
        }
        {
            System.out.println("***InnerClass Instance block****");
            System.out.println("The value a:"+a);
            System.out.println("The value b:"+b);
        }
        public void m2()
        {
            System.out.println("***InnerClass method m2()******");
            System.out.println("The value a:"+a);
            System.out.println("The value b:"+b);
        }


    }
}
