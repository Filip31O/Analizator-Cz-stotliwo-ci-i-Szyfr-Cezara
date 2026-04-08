import java.util.Scanner;

public class CaesarCipher {

    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {

            if (Character.isUpperCase(c)) {
                char ch = (char) ((c - 'A' + shift) % 26 + 'A');
                result.append(ch);

            } else if (Character.isLowerCase(c)) {
                char ch = (char) ((c - 'a' + shift) % 26 + 'a');
                result.append(ch);

            } else {
                result.append(c); // spacje, cyfry itd.
            }
        }

        return result.toString();
    }

    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - (shift % 26));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj tekst: ");
        String text = scanner.nextLine();

        System.out.print("Podaj przesunięcie: ");
        int shift = scanner.nextInt();

        String encrypted = encrypt(text, shift);
        String decrypted = decrypt(encrypted, shift);

        System.out.println("Zaszyfrowany tekst: " + encrypted);
        System.out.println("Odszyfrowany tekst: " + decrypted);

        scanner.close();
    }
}