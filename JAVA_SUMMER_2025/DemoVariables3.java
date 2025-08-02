package JAVA_SUMMER_2025;

public class DemoVariables3
{
    int a=10; // Instance Variable memory in object
    static int b=20;//Static Variables memory in Class
    void m1() // Instance method memory in Object
    {
        System.out.println("===Instance m1()====");
        System.out.println("The value of a="+a);
        System.out.println("The value of b="+b);
    }
    static void m2() // static method memory in Class
    {
        System.out.println("====Static m2()===");
        // System.out.println("The Value of a="+a);
        System.out.println("The value of b="+b);
    }

    public static void main(String args[])
    {
        DemoVariables3 ob = new DemoVariables3();
        ob.m1();//Instance method_call
        DemoVariables3.m2();//Static method_call
    }

}
