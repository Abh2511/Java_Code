package JAVA_SUMMER_2025;

public class ADD
{
    int num;
    ADD(int a,int b) {
        num = a + b;
    }
    void showADD()
    {
        System.out.println("ADD of two number is = "  +num);
    }
    public static void main(String [] args)
    {
        ADD ob = new ADD(4,6);
        ob.showADD();
    }
}
