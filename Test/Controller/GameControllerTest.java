package Controller;

import Model.Cel;
import Model.CelType;
import Model.GameBord;
import Model.Positie;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//Klasse GameControllerTest
//Controleert of GameController opdrachten goed doorgeeft aan GameBord en GameClock
public class GameControllerTest {

    //Testmethode plaatsCelZetCelOpGameBord
    //Controleert dat plaatsCel een cel op het GameBord zet
    @Test
    public void plaatsCelZetCelOpGameBord() {
        GameBord bord = new GameBord(10, 10);
        GameClock klok = new GameClock();
        GameController controller = new GameController(bord, klok);

        Positie positie = new Positie(5, 5);

        controller.plaatsCel(positie, CelType.CONWAY);

        Cel cel = bord.geefCel(positie);

        assertNotNull(cel);
        assertEquals(CelType.CONWAY, cel.getCelType());
    }

    //Testmethode verwijderCelHaaltCelVanGameBord
    //Controleert dat verwijderCel een cel van het GameBord haalt
    @Test
    public void verwijderCelHaaltCelVanGameBord() {
        GameBord bord = new GameBord(10, 10);
        GameClock klok = new GameClock();
        GameController controller = new GameController(bord, klok);

        Positie positie = new Positie(5, 5);

        controller.plaatsCel(positie, CelType.CONWAY);
        controller.verwijderCel(positie);

        assertNull(bord.geefCel(positie));
    }

    //Testmethode startSimulatieZetKlokActief
    //Controleert dat startSimulatie de klok actief maakt
    @Test
    public void startSimulatieZetKlokActief() {
        GameBord bord = new GameBord(10, 10);
        GameClock klok = new GameClock();
        GameController controller = new GameController(bord, klok);

        controller.startSimulatie();

        assertTrue(klok.isActief());
    }

    //Testmethode pauzeerSimulatieZetKlokNietActief
    //Controleert dat pauzeerSimulatie de klok niet actief maakt
    @Test
    public void pauzeerSimulatieZetKlokNietActief() {
        GameBord bord = new GameBord(10, 10);
        GameClock klok = new GameClock();
        GameController controller = new GameController(bord, klok);

        controller.startSimulatie();
        controller.pauzeerSimulatie();

        assertFalse(klok.isActief());
    }

    //Testmethode hervatSimulatieZetKlokActief
    //Controleert dat hervatSimulatie de klok weer actief maakt
    @Test
    public void hervatSimulatieZetKlokActief() {
        GameBord bord = new GameBord(10, 10);
        GameClock klok = new GameClock();
        GameController controller = new GameController(bord, klok);

        controller.startSimulatie();
        controller.pauzeerSimulatie();
        controller.hervatSimulatie();

        assertTrue(klok.isActief());
    }

    //Testmethode resetSimulatieMaaktBordLeegEnResetKlok
    //Controleert dat resetSimulatie het GameBord leeg maakt en de klok reset
    @Test
    public void resetSimulatieMaaktBordLeegEnResetKlok() {
        GameBord bord = new GameBord(10, 10);
        GameClock klok = new GameClock();
        GameController controller = new GameController(bord, klok);

        Positie positie = new Positie(5, 5);

        controller.plaatsCel(positie, CelType.CONWAY);
        klok.tick();

        controller.resetSimulatie();

        assertNull(bord.geefCel(positie));
        assertEquals(0, klok.getTickNummer());
        assertFalse(klok.isActief());
    }

    //Testmethode tickVanGameClockLaatControllerVolgendeGeneratieBerekenen
    //Controleert dat een tick via GameClock een volgende generatie berekent
    @Test
    public void tickVanGameClockLaatControllerVolgendeGeneratieBerekenen() {
        GameBord bord = new GameBord(10, 10);
        GameClock klok = new GameClock();
        GameController controller = new GameController(bord, klok);

        //Object midden
        //Kiest de positie die na de tick gevuld moet zijn
        Positie midden = new Positie(5, 5);

        //Conway-cel buren
        //Precies 3 Conway-buren rondom het midden plaatsen voor geboorte regel
        controller.plaatsCel(new Positie(4, 5), CelType.CONWAY);
        controller.plaatsCel(new Positie(5, 4), CelType.CONWAY);
        controller.plaatsCel(new Positie(6, 5), CelType.CONWAY);

        //Methode aanroep tick
        //GameClock meldt de GameController, die daarna het bord update
        klok.tick();

        Cel geborenCel =  bord.geefCel(midden);

        assertNotNull(geborenCel);
        assertEquals(CelType.CONWAY, geborenCel.getCelType());
    }

}
