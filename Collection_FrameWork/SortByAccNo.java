package Collection_FrameWork;

import java.util.Comparator;

public class SortByAccNo  implements Comparator
{
    public int compare(Object o1 , Object o2)
    {
        BankCustomer ob1 = (BankCustomer) o1;
        BankCustomer ob2 = (BankCustomer) o2;
        if(ob1.accNo  == ob2.accNo)
            return 0;
        else if(ob1.accNo> ob2.accNo)
            return 1;
        else return -1;
    }

}
