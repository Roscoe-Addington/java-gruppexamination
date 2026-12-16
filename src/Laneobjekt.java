public abstract class Laneobjekt {

    private String titel;
    private int antalExemplar;

    public Laneobjekt(String titel, int antalExemplar) {
        this.titel = titel;
        setAntalExemplar(antalExemplar);
    }
    public String getTitel() {
        return titel;
    }
    public int getAntalExemplar() {
        return antalExemplar;
    }
    public boolean setTitel(String titel) {
        if (titel.isBlank()) {
            System.out.println("Titeln får inte vara tom");
            return false;
        }
        this.titel = titel;
        return true;
    }
    public void setAntalExemplar(int antalExemplar) {
        if (antalExemplar < 0) {
            System.out.println("Antalet kan inte vara mindre än 0");
            return;
        }
        this.antalExemplar = antalExemplar;
    }

    // Abstrakt metod som subklasserna (t.ex. Bok och Tidskrift) måste skriva själva
    public abstract void visaInfo();
}


