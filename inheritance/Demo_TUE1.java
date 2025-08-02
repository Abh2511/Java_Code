package inheritance;
//08-07-2025
import java.util.*;
public class Demo_TUE1
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        B1 ob = new B1();
       // ob.add(20,30);
        System.out.println("The Sum of the number is = " +ob.add(22,33));
        System.out.println("The Sub of the number is =" +ob.sub(44,33));
        System.out.println("The MULTIPLICATION OF THE TWO NUMBER IS = " +ob.mul(44,55));
        System.out.println("THE DIVISION OF THE NUMBER IS =" +ob.div(33,11));


    }
}
