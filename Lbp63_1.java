import java.util.Scanner;
public class Lbp63_1
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n,c=0;
        n = obj.nextInt();
        while(n!=0)
        {
            if(n%2==1)
                c++;
            n=n/2;
        }
        System.out.println((c%2==0)?"even":"odd");
    }
}
