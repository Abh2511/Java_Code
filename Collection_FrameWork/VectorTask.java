package Collection_FrameWork;
import java.util.Scanner;
import java.util.Vector;
public class VectorTask
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        Vector<String> books = new Vector<String>();
        books.add("PERSONALITY DEVELOPMENT");
        books.add("HALF_GIRLFRIEND");
        books.add("HISTORY");
        books.add("GEOGRAPHY");
        books.add("SOCIAL SCIENCE");
        System.out.println("THE BOOKS IN A VECTOR ARE = " +books );

        books.remove(2);
        System.out.println("The books in vector are after removing" +books);
        books.add("NATONAL HISTORY");
        System.out.println("The new books are = " +books);
        books.remove(4);
        System.out.println("The books in vector are after removing last book" +books);
        System.out.println("The Books in the vector and the size of the vector is" +books.size());

    }
}
