package JAVA_SUMMER_2025;

public class M_Constructor
{
    M_Constructor()
    {
        System.out.println("Hello from Constructor");
    }
    void my_method()
    {
        System.out.println("Hello from Method");

    }
    public static void main(String args[])
    {
      M_Constructor obj  = new M_Constructor();
      obj.my_method();
    }
}
