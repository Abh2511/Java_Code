package I_H_R_C_E;

public class Cabc extends Pabc
{
    public static void m(int x ,int y ,int z)
    {
        System.out.println("****Cabc m(x,y,z)****");
        System.out.println("The value x:"+x);
        System.out.println("The value y:"+y);
        System.out.println("The value z:"+z);
    }
    public static void m(int x, int y)
    {
        System.out.println("****Cabc m(x)****");
        System.out.println("The value x:"+x);
        System.out.println("The value y:"+y);
    }
    public void access(int x ,int y ,int z)
    {
        super.m(x);
        this.m(x,y);
        this.m(x,y,z);

    }

}
