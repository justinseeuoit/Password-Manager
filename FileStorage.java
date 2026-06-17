import java.io.*;
import java.util.*;

public class FileStorage {
    private static final String FILE_NAME = "passwords.txt";

    public static void save(List<PasswordEntry> entries, String encryptedData) throws IOException {
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            writer.write(encryptedData);
        }
    }

    public static String load() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) return "";

        StringBuilder sb = new StringBuilder();
        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                sb.append(sc.nextLine());
            }
        }
        return sb.toString();
    }
}