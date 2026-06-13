import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        HashMap<String, String> contacts = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== SMART CONTACT SYSTEM =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display All Contacts");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Phone: ");
                String phone = sc.nextLine();

                contacts.put(name, phone);

                System.out.println("Contact Added!");
            }

            else if (choice == 2) {

                System.out.print("Enter Name to Search: ");
                String name = sc.nextLine();

                if (contacts.containsKey(name))
                    System.out.println("Phone: " + contacts.get(name));
                else
                    System.out.println("Contact Not Found");
            }

            else if (choice == 3) {

                System.out.print("Enter Name to Delete: ");
                String name = sc.nextLine();

                contacts.remove(name);

                System.out.println("Contact Deleted!");
            }

            else if (choice == 4) {

                System.out.println("All Contacts:");

                for (String key : contacts.keySet()) {
                    System.out.println(key + " -> " + contacts.get(key));
                }
            }

            else if (choice == 5) {

                System.out.println("Exiting...");
                break;
            }

            else {
                System.out.println("Invalid Choice");
            }
        }

        sc.close();
    }
}
