package JAVA_SUMMER_2025;

public class Math
{
    int num;
    Math(int n)     // Parameterize Constructor
    {
        num=n;
    }
    void ShowSq()
    {
        System.out.println("Square of"+num+"is:"+(num*num));
    }
    void showCube()
    {
        System.out.println("Cube of"+num+"is:"+(num*num*num));

    }
    public static void main(String [] args)
    {
        Math ob = new Math(2);
        Math ob2 = new Math(5);
        ob.ShowSq();
        ob.showCube();

    }

}
