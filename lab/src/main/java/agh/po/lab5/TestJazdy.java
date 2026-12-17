package agh.po.lab5;

public class TestJazdy {
    public static void main(String[] args) throws Exception {
        Samochod samochod = new Samochod("Fiat 126p", "KR 2026", 5);
        samochod.wlacz();
        samochod.wcisnijSprzeglo();
        samochod.zwiekszBieg();
        samochod.zwolnijSprzeglo();
        samochod.zwiekszObroty(1000);

        samochod.jedzDo(new Pozycja(100, 50));

        for (int i = 0; i < 20; i++) {
            System.out.println(samochod.getPozycja().getPozycja());
            Thread.sleep(100);
        }
    }
}
