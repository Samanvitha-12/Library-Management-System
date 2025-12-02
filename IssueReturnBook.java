import java.util.Scanner;

public class IssueReturn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean issued = false;

        System.out.print("Issue book? (yes/no): ");
        String choice = sc.nextLine();
        if(choice.equalsIgnoreCase("yes")) {
            issued = true;
            System.out.println("Book issued!");
        }

        System.out.print("Return book? (yes/no): ");
        choice = sc.nextLine();
        if(choice.equalsIgnoreCase("yes") && issued) {
            issued = false;
            System.out.println("Book returned!");
        }
    }
}