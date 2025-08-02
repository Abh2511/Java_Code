package THREADS;

public class Selection
{
    public void select (int n , String name)
    {
        if(n<=Available.available)
        {
            System.out.println(n+"Tickets booked for " +name);
            Available .available = Available .available -n;

        }
        else
        {
            System.out.println("Sorry ! no tickets available for" +name);
        }
    }
}
