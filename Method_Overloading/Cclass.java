package Method_Overloading;

public class Cclass extends Pclass
{
    public void m(int a ,int b, int c,int d)
    {
        this.m(a); // method with 3 aprameters in the same class
        System.out.println("===m(a,b,c,d)===");
        System.out.println("The Value of a="+a);
    }
    public void m(int a ,int b, int c)
    {
        super.m(a,b); //method with 2 para with two parameters.
        super.m(a,b); // method with 2 par Pclass Method
        System.out.println("===m(a,b,c)===");
        System.out.println("The Value c:"+c);
    }
}
