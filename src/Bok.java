public class Bok extends Laneobjekt {
    private final int antalSidor;

    public Bok(String titel, int antalExemplar, int antalSidor) {
        super(titel, antalExemplar);
        this.antalSidor = antalSidor;
    }
    public int getAntalSidor() {
        return antalSidor;
    }
    @Override
    public void visaInfo() {
        System.out.println(getTitel() + " - bok, " + antalSidor + " sidor, "
                + getAntalExemplar() + " ex.");
    }
}
