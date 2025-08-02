package Collection_FrameWork;
import java.util.*;
public class Leap
{
    public static void main(String[] args)
    {

        Scanner obj = new Scanner(System.in) ;
        System.out.println("Enter a Year");
        int year = obj.nextInt();
        if(year%4==0)
        {
            System.out.println("Year is a leap year");
        }
        else {
            System.out.println("Year is not a leap year");
        }

    }
}
