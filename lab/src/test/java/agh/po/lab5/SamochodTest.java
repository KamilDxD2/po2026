package agh.po.lab5;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class SamochodTest {

    @Test
    public void noArgumentConstructorKeepsDefaultGearCount() {
        Samochod samochod = new Samochod();

        assertEquals(0, samochod.skrzyniaBiegow.iloscBiegow);
    }

    @Test
    public void constructorCanConfigureGearCountForSimulator() {
        Samochod samochod = new Samochod(5);

        assertEquals(5, samochod.skrzyniaBiegow.iloscBiegow);
    }

    @Test
    public void toStringShowsModelAndRegistration() {
        Samochod samochod = new Samochod("Fiat 126p", "KR 2026", 5);

        assertEquals("Fiat 126p (KR 2026)", samochod.toString());
    }

    @Test
    public void carsKeepIndependentState() {
        Samochod fiat = new Samochod("Fiat 126p", "KR 2026", 5);
        Samochod syrena = new Samochod("Syrena 105", "KR 67890", 5);

        fiat.wlacz();

        assertEquals(0, syrena.getSilnik().getObroty());
    }
}
