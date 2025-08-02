import java.util.Scanner;
class UserLogin
{
    String userName,passWord;
    void setUserName(String uN)
    {
        userName=uN;
    }
    void setPassWord(String pW)
    {
        passWord=pW;

    }
    String getUserName()
    {
        return userName;
    }
    String getPassWord()
    {
        return passWord;

    }
    class Display2
    {
        void dis2(UserLogin ob)
        {
            System.out.println("====UserLogin Details====");
            System.out.println("UserName"+ob.getPassWord());
            System.out.println("PassWord"+ob.getPassWord());
        }
    }
}
public class DemoCon6
{
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        UserLogin ob = new UserLogin();
        System.out.println("Enter the UserName:");
        ob.setUserName(obj.nextLine());
        System.out.println("Enter the PassWord:");
        ob.setPassWord(obj.nextLine());
        //Display2 o  = new Display2();
        //o.dis2(ob);


    }

}
