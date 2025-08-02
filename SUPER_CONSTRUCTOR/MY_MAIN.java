package SUPER_CONSTRUCTOR;
class SuperClass
{
    SuperClass()
    {
        System.out.println("Super Class Constructor Called");
    }
}
class SubClass extends SuperClass
{
    SubClass()
    {
        super();
        System.out.println("SubClass Constructor is called");
    }
    void msg()
    {
        System.out.println("Hello World");
    }
}
public class MY_MAIN
{
    public static void main(String[] args) {
        SubClass obj = new SubClass();
        obj.msg();
    }
}
