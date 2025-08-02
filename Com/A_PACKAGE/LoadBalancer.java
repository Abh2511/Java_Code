package Com.A_PACKAGE;

import java.util.ArrayList;

public class LoadBalancer
{
    private ArrayList<Server> a1;
    private int currentIndex = 0;
    public LoadBalancer(ArrayList<Server> a1)
    {
        this.a1=a1;
    }

    public void distributeRequest(int requestId)
    {
        Server s =a1.get(currentIndex);
        s.handleRequests(requestId);
        currentIndex = (currentIndex+1)%a1.size();
    }
}
