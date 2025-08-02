package Collection_FrameWork;
import java.util.*;
import test.*;
public class DemoList4
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        ArrayList<BankCustomer> a1 = new ArrayList<BankCustomer>();
        System.out.println("Enter the number of Customers");
        int n = Integer.parseInt(obj.nextLine());
        System.out.println("Enter"+n+" Customers.....");
        for(int i=1;i<=n;i++)
        {
            System.out.println("===Customer===");
            System.out.println("Enter the AccNo");
            long accNO = Long.parseLong("Enter the name");
            String name = obj.nextLine();
            System.out.println("Enter the Balance");
            float bal = Float.parseFloat(obj.nextLine());
            a1.add(new BankCustomer(accNO ,name,bal));
        }

    }
}
