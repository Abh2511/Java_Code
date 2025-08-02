package STRING;
import java.util.Scanner;
public class DemoBuffer1
{
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        StringBuffer sb = new StringBuffer();
        System.out.println("default capacity:"+sb.capacity());
        System.out.println("length:"+sb.length());
        System.out.println("Enter the String");
        sb.append(obj.nextLine());
        System.out.println("sb:"+sb.toString());
        System.out.println("capacity:"+sb.capacity());
         System.out.println("length:"+sb.length());
        System.out.println("Enter the String:");
        sb.append(obj.nextLine());
        System.out.println("sb:"+sb.toString());
        System.out.println("capacity:"+sb.capacity());
        System.out.println("length:"+sb.length());
        System.out.println("Enter the String:");
        sb.append(obj.nextLine());
        System.out.println("sb:"+sb.toString());
        System.out.println("capacity:"+sb.capacity());
        System.out.println("length:"+sb.length());
        System.out.println("===INSERT()====");
        sb.insert(4,"NITHYD"); //Insert String by index value.
        System.out.println("sb:"+sb.toString());
        System.out.println("capacity:"+sb.capacity());
        System.out.println("length:"+sb.length());
        System.out.println("===DELETE()===");
        sb.delete(4,9);
        System.out.println("sb:"+sb.toString());
        System.out.println("capacity:"+sb.capacity());
        System.out.println("length:"+sb.length());




    }
}
