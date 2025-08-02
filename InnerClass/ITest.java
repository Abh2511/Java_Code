package InnerClass;

public interface ITest
{
    public static class SubClass2
    {
        public void m2(int a)
        {
            System.out.println("==m2(a)===");
            System.out.println("The value of a:"+a);
        }
    }
}
