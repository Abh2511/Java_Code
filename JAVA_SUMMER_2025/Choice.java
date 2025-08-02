package JAVA_SUMMER_2025;
import java.util.Scanner;
class Addition
{
    int add(int x ,int y)
    {
        return x+y;
    }

}
class Subtraction
{
    int sub(int x , int y)
    {
        return x-y;
    }

}
class Multiplication
{
    int mul(int x , int y)
    {
        return x*y;
    }
}
class Division
{
    float div(int x ,int y)
    {
        return (float)x/y;
    }
}
class ModDivision
{
    int modDiv(int x ,int y)
    {
        return x%y;
    }

}


public class Choice   //1 - 7 -22    // 16-5-25
{
    public static void main(String [] args)
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the Value1");
        int v1 = s.nextInt();
        System.out.println("Enter the Value2");
        int v2 = s.nextInt();
        System.out.println("1.add\n.sub\n3.mul\n4.div\n5.modDiv");
        System.out.println("Enter the choice");
        int choice = s.nextInt();
        switch(choice)
        {
            case 1:
                Addition ad = new Addition();
                int r1 = ad.add(v1,v2);
                System.out.println("Sum:"+r1);
                break;
            case 2:
                Subtraction sub  = new Subtraction();
                int r2  = sub.sub(v1,v2);
                System.out.println("Diff:"+r2);
                break;
            case 3:
                Division div =  new Division();
                float r3  = div.div(v1,v2);
                System.out.println("Division"+div);
                break;
            case 4:
                break;
            case 5:
                break;
            default :
                System.out.println("Invalid Choice");

        }// end of switch();

    }

}
