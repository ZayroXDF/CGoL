package Controller;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//Klasse GameClockTest
//Controleert of de GameClock ticks goed bijhoudt
public class GameClockTest {

    //testmethode tickVerhoogtTickNummer
    //Controleert dat een tick het ticknummer met 1 verhoogt
    @Test
    public void tickVerhoogtTickNummer() {
        GameClock klok = new GameClock();

        klok.tick();

        assertEquals(1, klok.getTickNummer());
    }

    //Testmethode tickStuurtTickNaarLuisteraar
    //Controleert dat een luisteraar het ticknummer ontvangt
    @Test
    public void tickStuurtTickNaarLuisteraar() {
        GameClock klok = new GameClock();

        //Array met 1 plek
        //Onthoudt welk ticknummer de luisteraar ontvangt
        long[] ontvangenTick = {0};

        //luisteraar met korte implementatie van interface / lambda
        //Slaat het ontvangen ticknummer op in ontvangenTick[0]
        TickLuisteraar luisteraar = tickNummer ->  ontvangenTick[0] = tickNummer;

        klok.voegLuisteraarToe(luisteraar);

        klok.tick();

        assertEquals(1, ontvangenTick[0]);
    }

    //Testmethode tickStuurtTickNaarMeerdereLuisteraars
    //Controleert dat twee luisteraars allebei hetzelfde ticknummer ontvangen
    @Test
    public void tickStuurtTickNaarMeerdereLuisteraars() {
        GameClock klok = new GameClock();

        //Arrays
        //Onthouden welke ticknummer elke luisteraar ontvangt
        long[] ontvangenTickEersteLuisteraar = {0};
        long[] ontvangenTickTweedeLuisteraar = {0};

        //Observer eerste luisteraar
        //Slaat het ontvangen ticknummer op voor luisteraar 1
        TickLuisteraar eersteLuisteraar = tickNummer -> ontvangenTickEersteLuisteraar[0] = tickNummer;

        //Observer tweede luisteraar
        //Slaat het ontvangen ticknummer op voor luisteraar 2
        TickLuisteraar tweedeLuisteraar = tickNummer -> ontvangenTickTweedeLuisteraar[0] = tickNummer;

        klok.voegLuisteraarToe(eersteLuisteraar);
        klok.voegLuisteraarToe(tweedeLuisteraar);

        klok.tick();

        assertEquals(1, ontvangenTickEersteLuisteraar[0]);
        assertEquals(1, ontvangenTickTweedeLuisteraar[0]);

    }

    //Testmethode resetTickNummerTerugNaarNul
    //Controleert dat reset het ticknummer terugzet naar 0
    @Test
    public void resetTickNummerTerugNaarNul() {
        GameClock klok = new GameClock();

        klok.tick();
        klok.tick();

        klok.reset();

        assertEquals(0, klok.getTickNummer());
    }

    //Testmethode start
    //Controleert dat start de klok actief maakt
    @Test
    public void startZetKlokActief() {
        GameClock klok = new GameClock();

        klok.start();

        assertTrue(klok.isActief());

        klok.pauzeer();
    }

    //Testmethode pauzeren
    //Controleert dat pauzeer de klok niet actief maakt
    @Test
    public void pauzeerZetKlokNietActief() {
        GameClock klok = new GameClock();

        klok.start();
        klok.pauzeer();

        assertFalse(klok.isActief());
    }

    //Testmethode hervat
    //Controleert dat hervat de klok opnieuw actief maakt
    @Test
    public void hervatZetKlokWeerActief() {
        GameClock klok = new GameClock();

        klok.start();
        klok.pauzeer();
        klok.hervat();

        assertTrue(klok.isActief());

        klok.pauzeer();
    }

    //testmethode versnelVerlaagtVertraging
    //Controleert dat versnel de vertraging lager maakt
    @Test
    public void versnelVerlaagtVertraging() {
        GameClock klok = new GameClock();

        klok.versnel();

        assertEquals(900, klok.getVertraging());
    }

    //Testmethode vertraagtVerhoogtvertrtaging
    //Controleert dat vertraag de vertraging hoger maakt
    @Test
    public void vertraagtVerhoogtvertrtaging() {
        GameClock klok = new GameClock();

        klok.vertraag();

        assertEquals(1100, klok.getVertraging());
    }

    //testmethode versnelGaatNietOnderHonderdMilliseconden
    //Controleert dat vertraging niet lager wordt dan 100ms
    @Test
    public void versnelGaatNietOnderHonderdMilliseconden() {
        GameClock klok = new GameClock();

        for(int i = 0; i < 20; i++) {
            klok.versnel();
        }

        assertEquals(100, klok.getVertraging());
    }

}
