package EXCEPTION_HANDLING;
import java.util.Scanner;
public class DemoException3 {
    public static void main(String args []) throws ClassNotFoundException,IllegalAccessException,InstantiationException
    {
        Class c   =Class.forName("Display");
        // Display ob = new Display();
        Display ob = (Display)c.newInstance();
        ob.dis(123);
    }
}
