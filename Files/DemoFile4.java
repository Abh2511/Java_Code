package Files;
import java.util.*;
import java.io.*;
public class DemoFile4
{
    public static void main(String[] args)
    {
        try {
            Scanner obj = new Scanner(System.in);
            System.out.println("Enter the UserName : ");
            String uN = obj.nextLine();
            System.out.println("Enter the MailId:");
            String mId = obj.nextLine();
            System.out.println("Enter the PhoneNo:");
            long phNo = obj.nextLong();
            Register ob1 = new Register(uN, mId, phNo, new Date());
            File f = new File("D:\\IMAGES\\Obj.txt");
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(ob1); // Serialization
            System.out.println("Object Stream Stored to File ");
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
