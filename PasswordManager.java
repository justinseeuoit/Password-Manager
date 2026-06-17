import java.util.*;

public class PasswordManager {
    private List<PasswordEntry> entries = new ArrayList<>();

    public void addEntry(PasswordEntry entry) {
        entries.add(entry);
    }

    public List<PasswordEntry> getAll() {
        return entries;
    }

    public PasswordEntry findByService(String service) {
        for (PasswordEntry e : entries) {
            if (e.getService().equalsIgnoreCase(service)) {
                return e;
            }
        }
        return null;
    }

    public boolean delete(String service) {
        return entries.removeIf(e -> e.getService().equalsIgnoreCase(service));
    }
}