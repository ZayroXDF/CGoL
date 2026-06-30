package Controller;

import Model.Cel;
import Model.CelType;
import Model.GameBord;
import Model.Positie;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//Klasse InvoerControllerTest
//Controleert of invoer acties goed worden doorgegeven aan GameController
public class InvoerControllerTest {

    //Testmethode plaatsCelGebruiktStandaardConwayType
    //Controleert dat InvoerController standaard Conway-cellen plaatst
    @Test
    public void plaatsCelGebruiktStandaardConwayType() {
        GameBord bord = new GameBord(10, 10);
        GameClock klok = new GameClock();
        GameController gameController = new GameController(bord, klok);
        InvoerController  invoerController = new InvoerController(gameController);

        Positie positie = new Positie(5, 5);

        invoerController.plaatsCelOpPositie(positie);

        Cel cel = bord.geefCel(positie);

        assertNotNull(cel);
        assertEquals(CelType.CONWAY, cel.getCelType());
    }

    //Testmethode verwerkCelTypeKeuzePlaatstAlternatieveCel
    //Controleert dat na keuze voor ALTERFNATIEF een Alternatieve-cel wordt geplaatst
    @Test
    public void verwerkCelTypeKeuzePlaatstAlternatieveCel() {
        GameBord bord = new GameBord(10, 10);
        GameClock klok = new GameClock();
        GameController gameController = new GameController(bord, klok);
        InvoerController  invoerController = new InvoerController(gameController);

        Positie positie = new Positie(5, 5);

        invoerController.verwerkCelTypeKeuze(CelType.ALTERNATIEF);
        invoerController.plaatsCelOpPositie(positie);

        Cel cel = bord.geefCel(positie);

        assertNotNull(cel);
        assertEquals(CelType.ALTERNATIEF, cel.getCelType());
    }

    //Testmethode verwijderCelOpPositieHaaltCelVanBord
    //Controleert dat InvoerController een cel kan verwijderen
    @Test
    public void verwijderCelOpPositieHaaltCelVanBord() {
        GameBord bord = new GameBord(10, 10);
        GameClock klok = new GameClock();
        GameController gameController = new GameController(bord, klok);
        InvoerController  invoerController = new InvoerController(gameController);

        Positie positie = new Positie(5, 5);

        invoerController.plaatsCelOpPositie(positie);
        invoerController.verwijderCelOpPositie(positie);

        assertNull(bord.geefCel(positie));
    }


}
