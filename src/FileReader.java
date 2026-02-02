import java.util.ArrayList;
import java.util.Scanner;

public class FileReader {
    // System log files (error log), Batch processing, Storing archives

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] students = new String[10];
        ArrayList<String> blackList = new ArrayList<>();
        //String firstName = input.nextLine();
        //System.out.println("My name is " + firstName);

        for (int i = 0; i < 3; i++) {
            System.out.println("Input a name for the blacklist: ");
            blackList.add(input.nextLine());
        }

        for (int i = 0; i < students.length; i++) {
            System.out.println("Input a name: ");
            students[i] = input.nextLine();
            for (int j = 0; i < blackList.size(); i++){
                if (students[i].equals(blackList.get(j))) System.out.println("The name is blacklisted");
                students[i] = null;
            }
        }



        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

    }
}
