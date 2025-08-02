import java.util.Scanner;
public class Lpb285 {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String[] s = obj.nextLine().split(" ");
        for (String ss : s) {
            System.out.println(ss.substring(0, 1).toUpperCase() + ss.substring(1) + " ");

        }

    }
}



