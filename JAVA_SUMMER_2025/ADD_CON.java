package JAVA_SUMMER_2025;

public class ADD_CON
{
    int num1 , num2;
    ADD_CON()
    {
        num1 = 10;
        num2 = 20;
    }
    void add()
    {
        int sum = num1 + num2;
        System.out.println("Sum:"+sum);
    }


    public static void main(String args [])
    {
        ADD_CON obj = new ADD_CON();
        obj.add(); // performs and displays addition

    }
}
