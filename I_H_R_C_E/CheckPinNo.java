package I_H_R_C_E;

public class CheckPinNo {
    public boolean k = false;

    public boolean varify(int pinNo)
    {
        switch (pinNo)
        {
            case 1111:
                k = true;
                break;
            case 2222:
                k = true;
                break;
            case 3333:
                k = true;
                break;
        } // end of switch
        return k;
    }
}
