package Collection_FrameWork;

import java.util.Comparator;

public class SortByName implements Comparator
{
    public int compare (Object o1 , Object o2)
    {
        BankCustomer ob1 = (BankCustomer) o1;
        BankCustomer ob2 = (BankCustomer) o2;
        int k = ob1.name.compareTo(ob2.name);
                if(k==0)
                    return 0;
                else if(k>0) return 1;
                else return -1;
    }
}
