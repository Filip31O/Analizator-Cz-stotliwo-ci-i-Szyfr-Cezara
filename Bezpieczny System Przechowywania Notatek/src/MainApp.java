import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AuthService authService = new AuthService();
        NoteService noteService = new NoteService();

        try {
            while (true) {
                System.out.println("\n1. Rejestracja");
                System.out.println("2. Logowanie");
                System.out.println("0. Wyjście");

                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 1) {
                    System.out.print("Login: ");
                    String user = scanner.nextLine();

                    System.out.print("Hasło: ");
                    String pass = scanner.nextLine();

                    authService.register(user, pass);

                } else if (choice == 2) {
                    System.out.print("Login: ");
                    String user = scanner.nextLine();

                    System.out.print("Hasło: ");
                    String pass = scanner.nextLine();

                    if (authService.login(user, pass)) {
                        System.out.println("Zalogowano");

                        while (true) {
                            System.out.println("\n1. Dodaj notatkę");
                            System.out.println("2. Pokaż notatki");
                            System.out.println("3. Szukaj");
                            System.out.println("0. Wyloguj");

                            int option = scanner.nextInt();
                            scanner.nextLine();

                            if (option == 1) {
                                System.out.print("Treść: ");
                                String note = scanner.nextLine();
                                noteService.addNote(note);

                            } else if (option == 2) {
                                noteService.showNotes();

                            } else if (option == 3) {
                                System.out.print("Szukaj frazy: ");
                                String keyword = scanner.nextLine();
                                noteService.search(keyword);

                            } else if (option == 0) {
                                break;
                            }
                        }

                    } else {
                        System.out.println("Błędne dane logowania!");
                    }

                } else if (choice == 0) {
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        scanner.close();
    }
}