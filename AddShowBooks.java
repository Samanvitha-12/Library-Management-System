import java.util.ArrayList;
import java.util.Scanner;

public class AddShowBooks {
    public static void main(String[] args) {
        ArrayList<String> books = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("How many books to add? ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for(int i = 0; i < n; i++) {
            System.out.print("Enter Book Title: ");
            String title = sc.nextLine();
            books.add(title);
        }

        System.out.println("\nList of Books:");
        for(String b : books) {
            System.out.println("- " + b);
        }
    }
}