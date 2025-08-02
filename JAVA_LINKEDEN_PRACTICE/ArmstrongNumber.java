package JAVA_LINKEDEN_PRACTICE;
import java.util.Scanner;
public class ArmstrongNumber
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        int arm = 0,a,b,c,d,no;
        System.out.println("Enter any number");
        no = obj.nextInt();
        d = no;
        while(no>0)
        {
            a = no%10;
            no = no/10;
            arm = arm+a*a*a;
        }
        if(arm == d)
        {
            System.out.println("The Given Number is armstrong number =" +arm);
        }
        else
        {
            System.out.println("Not Armstrong number");
        }

    }
}
