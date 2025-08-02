package Arrays;

public class Product
{
    public String code,name;
    public float price;
    public int qty;
    public Product(String code, String name, float price, int qty)
    {
        this.code = code;
        this.price = price;
        this.qty = qty;
        this.name = name;

    }
    public String toString ()
    {
        return code+"\t"+name+"\t"+price+"\t"+qty;
    }

}
