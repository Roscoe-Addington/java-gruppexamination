import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Bibliotek bibliotek = new Bibliotek();
    private static final String PERSONAL_LOSENORD = "bibliotek123";

    public static void main(String[] args) {
        // Meny använder funktionerna nedan utan att känna till klassen Bibliotek.
        // Den anonyma klassen kopplar menyvalen till bibliotekets metoder.
        Meny.Biblioteksfunktioner funktioner =
                new Meny.Biblioteksfunktioner() {
                    @Override
                    public void visaAlla() {
                        bibliotek.visaAlla();
                    }

                    @Override
                    public void sok() {
                        String sokord = lasText("Sök efter titel eller typ: ");
                        bibliotek.sokFritt(sokord);
                    }

                    @Override
                    public void laggTill() {
                        System.out.println("1. Bok");
                        System.out.println("2. Tidskrift");
                        int typ = lasVal("Välj typ: ", 1, 2);

                        String titel = lasText("Titel: ");
                        int exemplar = lasHeltal("Antal exemplar: ", 0);

                        if (typ == 1) {
                            int sidor = lasHeltal("Antal sidor: ", 1);
                            bibliotek.laggTill(new Bok(titel, exemplar, sidor));
                        } else {
                            int nummer = lasHeltal("Tidskriftens nummer: ", 1);
                            bibliotek.laggTill(new Tidskrift(titel, exemplar, nummer));
                        }
                    }

                    @Override
                    public void andra() {
                        if (!bibliotek.giltigtNummer(1)) {
                            System.out.println("Biblioteket är tomt.");
                            return;
                        }

                        bibliotek.visaMedNummer();
                        int nummer = lasHeltal("Vilket nummer vill du ändra? ", 1);
                        while (!bibliotek.giltigtNummer(nummer)) {
                            System.out.println("Det finns inget objekt med nummer " + nummer + ".");
                            nummer = lasHeltal("Vilket nummer vill du ändra? ", 1);
                        }

                        System.out.println("1. Ändra titel");
                        System.out.println("2. Ändra antal exemplar");
                        int val = lasVal("Välj vad du vill ändra: ", 1, 2);

                        if (val == 1) {
                            String titel = lasText("Ny titel: ");
                            bibliotek.andraTitel(nummer, titel);
                        } else {
                            int antal = lasHeltal("Nytt antal exemplar: ", 0);
                            bibliotek.andraAntalExemplar(nummer, antal);
                        }
                    }

                    @Override
                    public void taBort() {
                        if (!bibliotek.giltigtNummer(1)) {
                            System.out.println("Biblioteket är tomt.");
                            return;
                        }

                        bibliotek.visaMedNummer();
                        int nummer = lasHeltal("Vilket nummer vill du ta bort? ", 1);
                        while (!bibliotek.taBort(nummer)) {
                            nummer = lasHeltal("Vilket nummer vill du ta bort? ", 1);
                        }
                    }
                };

        Meny meny = new Meny(scanner, PERSONAL_LOSENORD, funktioner);
        meny.starta();
    }

    private static String lasText(String fraga) {
        while (true) {
            System.out.print(fraga);
            String text = scanner.nextLine().trim();

            if (!text.isEmpty()) {
                return text;
            }

            System.out.println("Texten får inte vara tom.");
        }
    }

    private static int lasHeltal(String fraga, int min) {
        while (true) {
            System.out.print(fraga);

            try {
                int tal = Integer.parseInt(scanner.nextLine().trim());
                if (tal >= min) {
                    return tal;
                }
            } catch (NumberFormatException e) {
                // Felmeddelandet nedan visas om inmatningen inte är ett heltal.
            }

            System.out.println("Ange ett heltal som är minst " + min + ".");
        }
    }

    private static int lasVal(String fraga, int min, int max) {
        while (true) {
            System.out.print(fraga);

            try {
                int val = Integer.parseInt(scanner.nextLine().trim());
                if (val >= min && val <= max) {
                    return val;
                }
            } catch (NumberFormatException e) {
                // Felmeddelandet nedan visas om inmatningen inte är ett heltal.
            }

            System.out.println("Välj ett heltal mellan " + min + " och " + max + ".");
        }
    }
}
