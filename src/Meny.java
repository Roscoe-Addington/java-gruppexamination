import java.util.Scanner;

public class Meny {
    public interface Biblioteksfunktioner {
        void visaAlla();
        void sok();
        void laggTill();
        void andra();
        void taBort();
    }

    private final Scanner scanner;
    private final String personalLosenord;
    private final Biblioteksfunktioner funktioner;

    public Meny(Scanner scanner, String personalLosenord,
                Biblioteksfunktioner funktioner) {
        this.scanner = scanner;
        this.personalLosenord = personalLosenord;
        this.funktioner = funktioner;
    }

    public void starta() {
        boolean avsluta = false;

        while (!avsluta) {
            System.out.println("\n=== Bibliotek ===");
            System.out.println("1. Visa alla böcker");
            System.out.println("2. Sök böcker");
            System.out.println("3. Logga in som personal");
            System.out.println("0. Avsluta");

            int val = lasVal(0, 3);

            switch (val) {
                case 1:
                    funktioner.visaAlla();
                    break;
                case 2:
                    funktioner.sok();
                    break;
                case 3:
                    loggaInPersonal();
                    break;
                case 0:
                    avsluta = true;
                    break;
                default:
                    break;
            }
        }

        System.out.println("Programmet avslutas.");
    }

    private void loggaInPersonal() {
        System.out.print("Ange personalens lösenord (0 avbryter): ");
        String inmatning = scanner.nextLine();

        if (inmatning.equals("0")) {
            return;
        }

        if (inmatning.equals(personalLosenord)) {
            System.out.println("Inloggningen lyckades.");
            personalMeny();
        } else {
            System.out.println("Fel lösenord. Du är kvar som gäst.");
        }
    }

    private void personalMeny() {
        boolean loggaUt = false;

        while (!loggaUt) {
            System.out.println("\n=== Personalmeny ===");
            System.out.println("1. Lägg till bok");
            System.out.println("2. Ändra bok");
            System.out.println("3. Ta bort bok");
            System.out.println("0. Logga ut");

            int val = lasVal(0, 3);

            switch (val) {
                case 1:
                    funktioner.laggTill();
                    break;
                case 2:
                    funktioner.andra();
                    break;
                case 3:
                    funktioner.taBort();
                    break;
                case 0:
                    loggaUt = true;
                    break;
                default:
                    break;
            }
        }
    }

    private int lasVal(int min, int max) {
        while (scanner.hasNextLine()) {
            String rad = scanner.nextLine().trim();

            try {
                int val = Integer.parseInt(rad);
                if (val >= min && val <= max) {
                    return val;
                }
            } catch (NumberFormatException e) {
                // Ogiltig text hanteras med meddelandet nedan.
            }

            System.out.println("Ogiltigt val. Ange ett heltal mellan "
                    + min + " och " + max + ".");
        }

        return 0;
    }
}