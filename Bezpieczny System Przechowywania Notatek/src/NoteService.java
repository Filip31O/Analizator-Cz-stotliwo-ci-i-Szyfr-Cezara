import java.util.ArrayList;
import java.util.List;

public class NoteService {

    private List<String> encryptedNotes = new ArrayList<>();
    private EncryptionService encryptionService = new EncryptionService();

    public void addNote(String note) throws Exception {
        String encrypted = encryptionService.encrypt(note);
        encryptedNotes.add(encrypted);
        System.out.println("Notatka zapisana (zaszyfrowana)");
    }

    public void showNotes() throws Exception {
        System.out.println("Twoje notatki:");
        for (String enc : encryptedNotes) {
            System.out.println("- " + encryptionService.decrypt(enc));
        }
    }

    public void search(String keyword) throws Exception {
        System.out.println("Wyniki wyszukiwania:");
        for (String enc : encryptedNotes) {
            String decrypted = encryptionService.decrypt(enc);
            if (decrypted.contains(keyword)) {
                System.out.println("- " + decrypted);
            }
        }
    }
}