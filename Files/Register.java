package Files;
import java.io.Serializable;
import java.util.*;
import java.io.*;
public class Register extends Object implements Serializable
{
    public String userName,mailId;
    public long phNo;
    public Date dTime;
    public Register(String userName , String mailId , long phNo , Date dTime)
    {
        this.userName = userName;
        this.mailId = mailId;
        this.dTime = dTime;
    }
    @Override
    public String toString()
    {
        return "UserName:"+userName+
                "\nMailId:"+mailId+
                "\nPhNo:"+phNo+
                "\nRefDateTime:"+dTime;

    }
}
