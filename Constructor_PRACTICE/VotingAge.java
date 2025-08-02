package Constructor_PRACTICE;
// PARAMETERIZED CONSTRUCTOR
public class VotingAge
{
    int eligibleAge;
    VotingAge(int age)
    {
        eligibleAge = age;
    }
    void isEligible(int user_age)
    {
        if(user_age>=eligibleAge)
        {
            System.out.println("You are Eligible for the voting");
        }
        else
        {
            System.out.println("You are not Eligible for Voting");
        }

    }
}
class VotingAgeCon
{
    public static void main(String[] args)
    {
        VotingAge v1 = new VotingAge(18); // for india
        v1.isEligible(15);
        VotingAge v2 = new VotingAge(16); // For Others
        v2.isEligible(23);
    }
}
