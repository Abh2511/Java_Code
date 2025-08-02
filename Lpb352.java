import java.util.Scanner;
public class Lpb352
{
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String s = obj.nextLine();
        StringBuffer sb = new StringBuffer();
        int n = obj.nextInt();
        int i;
        for (i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                sb.append(ch);

        }
        if (n < sb.length())
        {
            for (i = 0; i < n; i++)
                System.out.println(sb.charAt(i));
        } else
            System.out.println("invalid");
    }
}