package Files;
import java.util.*;
import java.io.*;
public class DemoFile5
{
    public static void main(String[] args)
    {
        try
        {
            File f = new File("D:\\IMAGES\\Obj.txt");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            Register ob2 = (Register)ois.readObject();
            System.out.println("=====Registration - Details =====");
            System.out.println(ob2.toString());
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

    }
}
