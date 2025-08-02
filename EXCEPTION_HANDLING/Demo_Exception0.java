package EXCEPTION_HANDLING;

public class Demo_Exception0
{
public static String name;
    public static void main(String args [])
    {
        int len = name.length(); // raises null pointer exception
        System.out.println("Name:"+name);
        System.out.println("Length of Name:"+len);

    }

}
