package STRING;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Str2
{
    public static void main(String[] args)
    {
            Scanner  obj = new Scanner(System.in);
            System.out.println("Enter a String");
            String str = obj.nextLine();
            StringTokenizer st = new StringTokenizer(str);

                while (st.hasMoreTokens()) {
                    String token = st.nextToken();
                    System.out.println(token + "\n");
                }






    }
}
