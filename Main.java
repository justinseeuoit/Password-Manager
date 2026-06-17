import java.util.*;

public class Main {
    public static void main(String[] args) {
        PasswordManager manager = new PasswordManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n*-- Password Manager --*");
            System.out.println("1. Add Entry");
            System.out.println("2. View All");
            System.out.println("3. Search");
            System.out.println("4. Delete");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Service: ");
                    String service = scanner.nextLine();

                    System.out.print("Username: ");
                    String username = scanner.nextLine();

                    System.out.print("Password: ");
                    String password = scanner.nextLine();

                    manager.addEntry(new PasswordEntry(service, username, password));
                }

                case 2 -> {
                    for (PasswordEntry e : manager.getAll()) {
                        System.out.println(e);
                    }
                }

                case 3 -> {
                    System.out.print("Service: ");
                    String search = scanner.nextLine();
                    System.out.println(manager.findByService(search));
                }

                case 4 -> {
                    System.out.print("Service: ");
                    String del = scanner.nextLine();
                    manager.delete(del);
                }

                case 5 -> {
                    System.out.println("Goodbye!");
                    return;
                }
            }
        }
    }
}