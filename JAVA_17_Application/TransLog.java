package JAVA_17_Application;

public record TransLog(long hAccNo , long bAccNo , float amt)
{
    public TransLog
    {
        if(amt<0)
        {
            throw new IllegalArgumentException("INVALID AMT");
        }
    }


}
