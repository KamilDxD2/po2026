package agh.po.lab5;

public class Samochod {
    Silnik silnik;
    SkrzyniaBiegow skrzyniaBiegow;
    Pozycja pozycja;
    private final String model;
    private final String numerRejestracyjny;

    public Samochod() {
        this("", "", 0);
    }

    public Samochod(int iloscBiegow) {
        this("", "", iloscBiegow);
    }

    public Samochod(String model, String numerRejestracyjny, int iloscBiegow) {
        this.model = model;
        this.numerRejestracyjny = numerRejestracyjny;
        silnik = new Silnik();
        skrzyniaBiegow = new SkrzyniaBiegow("", "", iloscBiegow);
        pozycja = new Pozycja();
    }

    public String getModel() {
        return model;
    }

    public String getNumerRejestracyjny() {
        return numerRejestracyjny;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzyniaBiegow;
    }

    public Pozycja getPozycja() {
        return pozycja;
    }

    public void wlacz() {
        silnik.uruchom();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzyniaBiegow.aktualnyBieg = 0;
    }

    @Override
    public String toString() {
        if (numerRejestracyjny.isBlank()) {
            return model.isBlank() ? "Samochód" : model;
        }
        return model.isBlank() ? numerRejestracyjny : model + " (" + numerRejestracyjny + ")";
    }
}
