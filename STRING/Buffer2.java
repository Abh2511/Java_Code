package STRING;
import java.util.Scanner;
public class Buffer2
{
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        StringBuffer sb = new StringBuffer();
        System.out.println("default capacity:"+sb.capacity());
        System.out.println("length:"+sb.length());
        System.out.println("Enter the String");
        sb.append(obj.nextLine());
        sb.reverse();
        System.out.println(sb);
    }
}
