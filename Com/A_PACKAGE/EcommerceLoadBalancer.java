package Com.A_PACKAGE;

import java.util.ArrayList;

public class EcommerceLoadBalancer
{
    public static void main(String[] args)
    {
        ArrayList<Server> server = new ArrayList<Server>();
        Server s1 = new Server("A");
        Server s2 = new Server("B");
        Server s3 = new Server("C");

        server.add(s1);
        server.add(s2);
        server.add(s3);

        LoadBalancer ob =new LoadBalancer(server);
        for(int i=1;i<=15;i++)
        {
            ob.distributeRequest(i);
        }
    }
}
