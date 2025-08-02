package THREADS;

import java.lang.Runnable;
import java.util.Date;

public class Login implements Runnable
{
    public void run() {
        for(int i=1;i<=5;i++) {
            System.out.println("Raj..Login process..."+new Date());
            try {
                Thread.sleep(2000);
            }catch(Exception e) {e.printStackTrace();}
        }//end of loop
    }

}
