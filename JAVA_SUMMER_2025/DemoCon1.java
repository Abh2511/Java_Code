package JAVA_SUMMER_2025;
class CTest1
{
    static
    {
        System.out.println("====Static Block ====");
    }

    CTest1()
    {
        System.out.println("===Constructor without parameters ===");
    }
    void dis()
    {
        System.out.println("===Instance method dis()====");

    }
}
public class DemoCon1
{
    public static void main(String []args)
    {

        CTest1 ob = new CTest1(); // Constructor call
        ob.dis(); // Method call
    }
}
