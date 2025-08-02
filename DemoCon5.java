import java.util.Scanner;
// Practice Program in video No 8/7/22  Doing on 18/5/25
class BookDetails
{
    //Instance Variable
    String bCode,bName,bAuthor;
    float bPrice;
    int bQty;

    void getBookDetails()
    {
        System.out.println("===BookDetails===");
        System.out.println("BookCode"+bCode);
        System.out.println("BookName"+bName);
        System.out.println("BookAuthor"+bAuthor);
        System.out.println("BookPrice"+bPrice);
        System.out.println("BookQty"+bQty);
    }
}

public class DemoCon5
{
    public static void main(String args [])
    {
        Scanner obj = new Scanner(System.in);
        BookDetails ob =  new BookDetails();
        System.out.println("Enter the BookCode");
        ob.bCode = obj.nextLine();
        System.out.println("Enter the BookName:");
        ob.bName = obj.nextLine();
        System.out.println("Enter the Book Author:");
        ob.bAuthor = obj.nextLine();
        System.out.println("Enter the BookPrice");
        ob.bPrice = obj.nextFloat();
        System.out.println("Enter the BookQty:");
        ob.bQty = obj.nextInt();
        ob.getBookDetails();


    }
}
