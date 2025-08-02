package Local_Member_Inner_Class;

public class SubClass1 {
    public void m1()
    {
        class SubClass2{
            public void m2(int a)
            {
                System.out.println("-----m2(a)---");
                System.out.println("The value a:"+a );
            }


        } //Instance Member Inner Class
        SubClass2 ob2 = new SubClass2();
        ob2.m2(23456);
    } // OuterClass Instance Method

    public static void m11()
    {
        class SubClass22
        {
            public void m22(int b)
            {
                System.out.println("-----m22(b)---");
                System.out.println("The value of b:"+b);
            }
        } //Static member inner class
        SubClass22 ob22 = new SubClass22();
        ob22.m22(23);

    }
} // Outer Class

