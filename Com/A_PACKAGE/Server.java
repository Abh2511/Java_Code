package Com.A_PACKAGE;

public class Server
{
    private String name;
    public Server(String name)
    {
        this.name = name;
    }
    public void handleRequests(int requestId)
    {
        System.out.println("Server " +name+  "is handling the request id: " +requestId);
    }
}
