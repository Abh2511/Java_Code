package assignment;

public class BranchVerification
{
    public boolean verify (String br)
    {
        return switch(br)
        {
            case "CSE":yield true;
            case "ETC": yield true;
            case "AI": yield true;
            default: yield false;
        };
    }
}
