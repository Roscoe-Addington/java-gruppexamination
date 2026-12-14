public class Tidskrift extends Laneobjekt {

    private final int nummer;

    public Tidskrift(String titel, int antalExemplar, int nummer) {
        super(titel, antalExemplar);
        this.nummer = nummer;
    }

    public int getNummer() {
        return nummer;
    }

    @Override
    public void visaInfo() {
        System.out.println(getTitel() + " – tidskrift, nr " + nummer + ", "
                + getAntalExemplar() + " ex.");
    }
}

