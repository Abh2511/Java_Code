package GENERALIZATION;

public class DemoGeneralization2
{
    public static void main(String [] args)
    {
        //Genearlization
        ITest ob = (ITest) new IClass();
        ob.dis1(56);
        ob.dis2(269);
        //ob.dis3(234);
        // Specialization_Synatx
        CClass ob2 = (CClass) new CClass();

    }
}
