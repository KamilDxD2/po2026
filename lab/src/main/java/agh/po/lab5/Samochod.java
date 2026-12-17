package agh.po.lab5;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Samochod extends Thread {
    private final List<SamochodListener> listeners = new CopyOnWriteArrayList<>();
    private volatile Pozycja cel;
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
        this(model, numerRejestracyjny, iloscBiegow, new Silnik("Fiat", "1.2 8V", 3000, 120, 6000));
    }

    public Samochod(String model, String numerRejestracyjny, int iloscBiegow, Silnik silnik) {
        this.model = model;
        this.numerRejestracyjny = numerRejestracyjny;
        this.silnik = silnik;
        skrzyniaBiegow = new SkrzyniaBiegow("Fiat", "C510", 1500, 40, iloscBiegow,
                new Sprzeglo("Sachs", "Standard", 400, 6));
        pozycja = new Pozycja();
        setDaemon(true);
        start();
    }

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !pozycja.rowna(docelowa)) {
                pozycja.przemiesc(dt, getPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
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

    public int getWaga() {
        return silnik.getWaga() + skrzyniaBiegow.getWaga() + skrzyniaBiegow.getSprzeglo().getWaga();
    }

    public double getPredkosc() {
        if (silnik.getObroty() == 0 || skrzyniaBiegow.getBieg() == 0
                || skrzyniaBiegow.getSprzeglo().isWcisniete()) {
            return 0;
        }
        return silnik.getObroty() * skrzyniaBiegow.getBieg() / 200.0;
    }

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public void wlacz() {
        silnik.uruchom();
        notifyListeners();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        skrzyniaBiegow.aktualnyBieg = 0;
        notifyListeners();
    }

    public void zwiekszBieg() throws Exception {
        skrzyniaBiegow.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception {
        skrzyniaBiegow.zmniejszBieg();
        notifyListeners();
    }

    public void zwiekszObroty(int zmiana) {
        silnik.zwiekszObroty(zmiana);
        notifyListeners();
    }

    public void zmniejszObroty(int zmiana) {
        silnik.zmniejszObroty(zmiana);
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        skrzyniaBiegow.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        skrzyniaBiegow.getSprzeglo().zwolnij();
        notifyListeners();
    }

    @Override
    public String toString() {
        if (numerRejestracyjny.isBlank()) {
            return model.isBlank() ? "Samochód" : model;
        }
        return model.isBlank() ? numerRejestracyjny : model + " (" + numerRejestracyjny + ")";
    }
}
