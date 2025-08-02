import java.util.Scanner;
public class Lbp61
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        String s = obj.nextLine();
        String ss[] = {"break","case","continue","default","else","for","goto","if","else","return"};
        boolean flag = false;
        for(String sss:ss)
        {
            if(sss.equals(s))
            {
                flag=true;
                break;
            }
        }
        System.out.println(flag);
    }
}
