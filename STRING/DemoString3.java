package STRING;
import java.util.Scanner;
public class DemoString3 {
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a String :");
        String str = obj.nextLine();
        String obj1 = str.substring(4);
        String obj2 = str.substring(2,5);
        System.out.println("obj1:"+obj1.toString());
        System.out.println("obj2:"+obj2.toString());
    }
}
