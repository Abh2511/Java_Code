package Com.A_PACKAGE;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ClassA
{
    public static void lastSeen(String userName)
    {
        LocalDateTime lastSeen = LocalDateTime.now();
        DateTimeFormatter formatterlastSeen = DateTimeFormatter.ofPattern("d-MMM-YYYY HH:mm:ss");
        String D_time = lastSeen.format(formatterlastSeen);
        System.out.println(userName+" logged out .Last Seen :" +D_time);

    }

    public static void main(String[] args)
    {
        Scanner obj =  new Scanner(System.in);
        System.out.println("Enter your Name");
        String name = obj.nextLine();
        System.out.println("Welcome "+name+" please enter 'logout' to exit.");
        while(true)
        {

            if("logout".equals(obj.nextLine()))
            {
                lastSeen(name);
                break;
            }
            else
            {
                System.out.println("Invalid Command");
                System.out.println("Try Again !!!");

            }
        }

    }
}
