package STRING;
import java.util.Scanner;
public class DemoString7
{
    public static void main(String args [])
    {
        Scanner obj = new Scanner (System.in);
        String s1 = new String("JAVA");
        String s2 = new String("JAVA");
        System.out.println("==== New Operator Process===");
        if(s1==s2){
            System.out.println("Strings are equal");
        }
        else {
            System.out.println("Strings are  Not - Equal");

        }
        String s3 = "JAVA";
        String s4 = "JAVA";
        System.out.println("===+String Literal Process===");
        if(s3 == s4)
        {
            System.out.println("Strings are equal...");
        }
        else
        {
            System.out.println("Strings are Not-Equla...");
        }
    }
}
