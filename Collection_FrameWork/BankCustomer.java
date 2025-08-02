package Collection_FrameWork;

public class BankCustomer extends Object
{
    public long accNo;
    public String name;
    public float balance;
    public BankCustomer(long accNo,String name, float balance)
    {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
    }
    public String toString()
    {
        return accNo + "\t"+name+"\t"+balance;
    }

}
