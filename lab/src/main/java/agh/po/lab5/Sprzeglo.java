package agh.po.lab5;

public class Sprzeglo extends Komponent {
    boolean stanSprzegla;

    public Sprzeglo() {
        super();
    }

    public Sprzeglo(String producent, String model) {
        super(producent, model);
    }

    public Sprzeglo(String producent, String model, double cena, int waga) {
        super(producent, model, cena, waga);
    }

    public void wcisnij() {
        stanSprzegla = true;
    }

    public void zwolnij() {
        stanSprzegla = false;
    }

    public boolean isWcisniete() {
        return stanSprzegla;
    }
}
