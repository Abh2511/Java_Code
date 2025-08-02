package Files;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class Create_File_N_Write
{
    public static void main(String [] args) throws IOException
    {
        File f = new File("D:IT");
        String msg = "JAVA IS AN OOP LANGAUGE";
        byte buffer[] = msg.getBytes();
        FileOutputStream fos = new FileOutputStream(f);
        fos.write(buffer);
        fos.close();

    }
}
