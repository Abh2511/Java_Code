package Method_Overloading;

public class Cclass1 extends Pclass1
{
    public static void m(int x,int y, int z)
    {
        System.out.println("====Cclass m(x)===");
        System.out.println("The value x:"+x);
        System.out.println("The value y:"+y);
        System.out.println("The value z:"+z);
    }
    public static void m(int p ,float q)
    {
        System.out.println("====Cclass m(p,q)===");
        System.out.println("The value p:" +p);
        System.out.println("The value q:" +q);
    }
    public void access(int x, int y,int z ,int p, float q) // Instance method
    {
        super.m(x,y);
        this.m(x,y,x);
        this.m(p,q);
    }
}
