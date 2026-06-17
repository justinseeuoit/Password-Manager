import java.io.*;
import java.util.Base64;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
 
public class KeyStorage {
 
    private static final String KEY_FILE = "secret.key";
 
    // Loads the saved AES key if one exists; otherwise generates a new one and saves it.
    public static SecretKey loadOrCreateKey() throws Exception {
        File file = new File(KEY_FILE);
 
        if (file.exists()) {
            String encoded = new String(java.nio.file.Files.readAllBytes(file.toPath())).trim();
            byte[] decoded = Base64.getDecoder().decode(encoded);
            return new SecretKeySpec(decoded, "AES");
        }
 
        SecretKey key = CryptoUtil.generateKey();
        String encoded = Base64.getEncoder().encodeToString(key.getEncoded());
        try (FileWriter writer = new FileWriter(KEY_FILE)) {
            writer.write(encoded);
        }
        return key;
    }
}