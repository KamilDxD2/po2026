package agh.po.lab5;

public enum RodzajSilnika {
    BENZYNOWY("Fiat", "Benzynowy 1.6", 6000, 120, 6500),
    DIESEL("VW", "Diesel 2.0 TDI", 9500, 165, 4500);

    private final String producent;
    private final String model;
    private final double cena;
    private final int waga;
    private final int maxObroty;

    RodzajSilnika(String producent, String model, double cena, int waga, int maxObroty) {
        this.producent = producent;
        this.model = model;
        this.cena = cena;
        this.waga = waga;
        this.maxObroty = maxObroty;
    }

    public Silnik utworz() {
        return new Silnik(producent, model, cena, waga, maxObroty);
    }

    @Override
    public String toString() {
        return producent + " " + model;
    }
}
