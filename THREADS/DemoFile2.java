//package THREADS;
//import java.io.*;
//import java.util.*;
//public class DemoFile2
//{
//    public static void main(String[] args)
//    {
//        Scanner obj = new Scanner(System.in);
//        File f1 = new File(obj.nextLine());
//        if(f1.exists())
//        {
//            FileInputStream fis = new FileInputStream(f1);
//            System.out.println("Enter the fPath and fname(Destination)");
//            File f2 = new File(obj.nextLine());
//            FileOutputStream fos = new FileOutputStream(f2);
//            int k;
//            while((k=fis.read()!=-1))
//            {
//                fis.write(k);
//            } // end of while
//            System.out.println("File Copied Successfully ");
//
//        }
//        else
//        {
//            System.out.println("Invalid fPath or FName  ");
//
//        }
//    }
//}
