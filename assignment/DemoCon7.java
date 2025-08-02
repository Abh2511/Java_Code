package assignment;
import java.util.Scanner;
// Practice Program in video No 8/7/22  Doing on 18/5/25
class UserDetails {
    //Instance variables
    String uName, pWord, fName, lName, city, state, mId;
    long phNo;
    //Construct to initialize Instance variables

    UserDetails(String uName, String pWord, String fName,String lName,
                String city, String state, String mId, long phNo)
    {
        this.uName = uName;
        this.pWord = pWord;
        this.fName = fName;
        this.lName = lName;
        this.city = city;
        this.state = state;
        this.mId = mId;
        this.phNo = phNo;
    }

    void getUserDetails() {
        System.out.println("====UserDetails===");
        System.out.println("UserName:" + uName);
        System.out.println("PassWord:" + pWord);
        System.out.println("FirstName:" + fName);
        System.out.println("LastName:" + lName);
        System.out.println("City:" + city);
        System.out.println("State:" + state);
        System.out.println("MailId:" + mId);
        System.out.println("PhoneNo:" + phNo);
    }
}
public class DemoCon7 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the UserName:");
        String uN = s.nextLine();
        System.out.println("Enter the PassWord:");
        String pW = s.nextLine();
        System.out.println("Enter the FirstName:");
        String fN = s.nextLine();
        System.out.println("Enter the LastName:");
        String lN = s.nextLine();
        System.out.println("Enter the City:");
        String cty = s.nextLine();
        System.out.println("Enter the State:");
        String st = s.nextLine();
        System.out.println("Enter the MailId:");
        String md = s.nextLine();
        System.out.println("Enter the PhoneNo:");
        long pno = s.nextLong();
        UserDetails ud =
                new UserDetails(uN, pW, fN, lN, cty, st, md, pno);
        ud.getUserDetails();
    }
}
