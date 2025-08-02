package POLYMORPHISM;

public class DemoPoly
{
    public static void main(String args [])
    {
        //PTest ob = new PTest(); //Con_Call
       // System.out.println("The Value of x" +ob.x); // Error
        //ob.access( );
        // ob.m1() // Error
        PTest.ob.access();
    }

}
