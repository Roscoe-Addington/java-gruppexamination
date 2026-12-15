import java.util.ArrayList;

public class Bibliotek {

    // Lista som lagrar alla låneobjekt (Krav 4)
    private ArrayList<Laneobjekt> lista = new ArrayList<>();

    // Konstruktor som lägger in fyra startobjekt av två sorter (Krav 4)
    public Bibliotek() {
        // Lägger till två böcker med titel, antal exemplar och antal sidor
        lista.add(new Bok("Sagan om ringen", 3, 423));
        lista.add(new Bok("House of Leaves", 2, 709));

        // Lägger till två tidskrifter (parametrar justeras när Tidskrift är klar)
        lista.add(new Tidskrift("Ny Teknik", 5, 12));
        lista.add(new Tidskrift("Bilsport", 1, 4));
    }

    // Visar alla objekt genom att anropa den abstrakta metoden (Krav 5)
    public void visaAlla() {
        // Kollar om listan är tom
        if (lista.isEmpty()) {
            System.out.println("Biblioteket är tomt.");
        } else {
            // Loopar igenom listan och skriver ut varje objekt
            for (Laneobjekt objekt : lista) {
                objekt.visaInfo();
            }
        }
    }

    // Söker på ett fält: titel (Krav 6)
    public void sokPaTitel(String sokord) {
        // Håller koll på om vi hittar en träff
        boolean hittad = false;
        // Gör om sökordet till små bokstäver
        String sok = sokord.toLowerCase();

        // Loopar igenom listan och kollar titeln
        for (Laneobjekt objekt : lista) {
            if (objekt.getTitel().toLowerCase().contains(sok)) {
                objekt.visaInfo();
                hittad = true;
            }
        }

        // Meddelar om inget hittades
        if (!hittad) {
            System.out.println("Inga träffar hittades.");
        }
    }

    // Söker fritt på delar av ord i två fält (Krav 6)
    public void sokFritt(String sokord) {
        // Håller koll på om vi hittar någon träff
        boolean hittad = false;
        // Gör om sökordet till små bokstäver
        String sok = sokord.toLowerCase();

        // Loopar igenom och söker i både titel och antal exemplar
        for (Laneobjekt objekt : lista) {
            String titel = objekt.getTitel().toLowerCase();
            String antal = "" + objekt.getAntalExemplar();

            if (titel.contains(sok) || antal.contains(sok)) {
                objekt.visaInfo();
                hittad = true;
            }
        }

        // Meddelar om inget hittades
        if (!hittad) {
            System.out.println("Inga träffar hittades.");
        }
    }
}