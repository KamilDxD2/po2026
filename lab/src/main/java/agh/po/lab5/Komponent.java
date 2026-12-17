package agh.po.lab5;

public class Komponent {
    private String producent;
    private String model;
    private double cena;
    private int waga;

    public Komponent() {
        this("", "");
    }

    public Komponent(String producent, String model) {
        this(producent, model, 0, 0);
    }

    public Komponent(String producent, String model, double cena, int waga) {
        this.producent = producent;
        this.model = model;
        this.cena = cena;
        this.waga = waga;
    }

    public String getProducent() {
        return this.producent;
    }

    public String getModel() {
        return this.model;
    }

    public double getCena() {
        return this.cena;
    }

    public int getWaga() {
        return this.waga;
    }
}
