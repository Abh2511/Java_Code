package I_H_R_C_E;

public class Cxyz extends Pxyz
{
    public void m(int a ,int b , int c ,int d)
    {
        this.m(a,b,c);
        System.out.println("The value d:"+d);
    }
    public void m(int a , int b ,int c)
    {
        super.m(a,b);
        System.out.println("The Value c:" +c);
    }

}

