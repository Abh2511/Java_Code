package test;
import test.*;
import java.util.Scanner;
public class DemoRef1
{
    public static void main(String args [])
    {
        Scanner obj= new Scanner(System.in);
        Address ad = new Address();// Con_call;
        Employee e = new Employee(ad);//Con_call;
    }
}