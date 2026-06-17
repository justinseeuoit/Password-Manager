import java.util.*;
import javax.crypto.SecretKey;

public class Main {

    public static void main(String[] args) throws Exception {
        PasswordManager manager = new PasswordManager();
        Scanner scanner = new Scanner(System.in);

        // 1. Get (or create) the encryption key, then load any saved entries.
        SecretKey key = KeyStorage.loadOrCreateKey();
        loadEntries(manager, key);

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
                    saveEntries(manager, key); // persist immediately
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
                    boolean removed = manager.delete(del);
                    if (removed) {
                        saveEntries(manager, key); // persist immediately
                    }
                }
                case 5 -> {
                    saveEntries(manager, key); // final save just in case
                    System.out.println("Goodbye!");
                    return;
                }
            }
        }
    }

    // Turns the in-memory entries into one encrypted blob and writes it to passwords.txt
    private static void saveEntries(PasswordManager manager, SecretKey key) {
        try {
            StringBuilder sb = new StringBuilder();
            for (PasswordEntry e : manager.getAll()) {
                sb.append(e.toString()).append("\n"); // "service,username,password"
            }
            String encrypted = CryptoUtil.encrypt(sb.toString(), key);
            FileStorage.save(manager.getAll(), encrypted);
        } catch (Exception ex) {
            System.out.println("Failed to save passwords: " + ex.getMessage());
        }
    }

    // Reads passwords.txt (if present), decrypts it, and rebuilds the manager's entries
    private static void loadEntries(PasswordManager manager, SecretKey key) {
        try {
            String stored = FileStorage.load();
            if (stored.isEmpty()) return; // nothing saved yet

            String decrypted = CryptoUtil.decrypt(stored, key);
            for (String line : decrypted.split("\n")) {
                if (line.isBlank()) continue;
                String[] parts = line.split(",", 3); // service,username,password
                if (parts.length == 3) {
                    manager.addEntry(new PasswordEntry(parts[0], parts[1], parts[2]));
                }
            }
        } catch (Exception ex) {
            System.out.println("Failed to load passwords: " + ex.getMessage());
        }
    }
}