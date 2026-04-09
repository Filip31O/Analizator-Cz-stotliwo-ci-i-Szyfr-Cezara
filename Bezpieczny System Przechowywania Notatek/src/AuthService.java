import java.security.MessageDigest;
import java.util.HashMap;

public class AuthService {

    private HashMap<String, User> users = new HashMap<>();

    public String hashPassword(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = md.digest(password.getBytes());

        StringBuilder hex = new StringBuilder();
        for (byte b : hashBytes) {
            hex.append(String.format("%02x", b));
        }
        return hex.toString();
    }

    public void register(String username, String password) throws Exception {
        if (users.containsKey(username)) {
            System.out.println("Użytkownik już istnieje");
            return;
        }

        String hashed = hashPassword(password);
        users.put(username, new User(username, hashed));
        System.out.println("Rejestracja udana");
    }

    public boolean login(String username, String password) throws Exception {
        if (!users.containsKey(username)) {
            return false;
        }

        String hashed = hashPassword(password);
        return users.get(username).getPasswordHash().equals(hashed);
    }
}