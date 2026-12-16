import java.util.ArrayList;
import java.util.List;

public class Bibliotek {

    // Lista som lagrar alla låneobjekt (Krav 4)
    private List<Laneobjekt> lista = new ArrayList<>();

    // Konstruktor som lägger in fyra startobjekt av två sorter (Krav 4)
    public Bibliotek() {
        // Lägger till två böcker med titel, antal exemplar och antal sidor
        lista.add(new Bok("Sagan om ringen", 3, 423));
        lista.add(new Bok("House of Leaves", 2, 709));

        // Lägger till två tidskrifter med titel, antal exemplar och nummer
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

    // Söker fritt på delar av ord i två fält: titel och objekttyp (Krav 6)
    public void sokFritt(String sokord) {
        // Håller koll på om vi hittar någon träff
        boolean hittad = false;
        // Gör om sökordet till små bokstäver
        String sok = sokord.toLowerCase();

        // Loopar igenom och söker i både titel och typ av objekt
        for (Laneobjekt objekt : lista) {
            // Hämtar titeln i små bokstäver
            String titel = objekt.getTitel().toLowerCase();
            // Kollar om objektet är en bok eller tidskrift
            String typ = "tidskrift";
            if (objekt instanceof Bok) {
                typ = "bok";
            }

            if (titel.contains(sok) || typ.contains(sok)) {
                objekt.visaInfo();
                hittad = true;
            }
        }

        // Meddelar om inget hittades
        if (!hittad) {
            System.out.println("Inga träffar hittades.");
        }
    }

    // Visar listan med nummer så att personalen kan välja ett objekt (index-loop, Teori 2)
    public void visaMedNummer() {
        for (int i = 0; i < lista.size(); i++) {
            System.out.print((i + 1) + ". ");
            lista.get(i).visaInfo();
        }
    }

    //Kontrollerar att numret finns (krav 9)
    private boolean giltigtNummer(int nummer) {
        return nummer >= 1 && nummer <= lista.size();
    }

    // Lägga till
    public void laggTill(Laneobjekt objekt) {
        lista.add(objekt);
        System.out.println("Tillagd: " + objekt.getTitel());
    }

    // Ta bort
    public boolean taBort(int nummer) {
        if (!giltigtNummer(nummer)) {
            System.out.println("Det finns inget objekt med nummer " + nummer + ".");
            return false;
        }
        Laneobjekt borttagen = lista.remove(nummer - 1);
        System.out.println("Borttagen: " + borttagen.getTitel());
        return true;
    }

    // Ändra antal exemplar - går via settern så att krav 3 gäller (krav 7)
    public boolean andraAntalExemplar(int nummer, int nyttAntal) {
        if (!giltigtNummer(nummer)) {
            System.out.println("Det finns inget objekt med nummer " + nummer + ".");
            return false;
        }
        Laneobjekt objekt = lista.get(nummer - 1);
        return objekt.setAntalExemplar(nyttAntal);
    }

    // Ändra titel - går via settern så att tom titel stoppas (krav 3 och 7)
    public boolean andraTitel(int nummer, String nyTitel) {
        if (!giltigtNummer(nummer)) {
            System.out.println("Det finns inget objekt med nummer " + nummer + ".");
            return false;

        }
        Laneobjekt objekt = lista.get(nummer - 1);
        return objekt.setTitel(nyTitel);
    }
}
