package Controller;

import Model.CelType;
import Model.Positie;

//Klasse InvoerController
//Verwerkt gebruikersinvoer en geeft acties door aan GameController
public class InvoerController {

    //Attribuut gameController
    //Bewaart de centale controller die acties uitvoert op het spel
    private GameController gameController;

    //Attribuut gekozenCelType
    //Bewaart welke celtype gekozen is om te plaatsen
    private CelType gekozenCelType;

    //Constructor InvoerController
    //Maakt een InvoerController die opdrachten doorgeeft aan GameController
    public InvoerController(GameController gameController) {
        this.gameController = gameController;
        this.gekozenCelType = CelType.CONWAY;
    }

    //Methode verwerkCelTypeKeuze
    //Onthoudt welk celtype geplaats moet worden bij een klik
    public void verwerkCelTypeKeuze(CelType celType) {
        gekozenCelType = celType;
    }

    //Methode plaatsCelOpPositie
    //Plaatst het gekozen celtype op de gegeven positie
    public void plaatsCelOpPositie(Positie positie) {
        gameController.plaatsCel(positie, gekozenCelType);
    }

    //Methode verwijderCelOpPositie
    //Verwijdert de cel op de gegeven positie
    public void verwijderCelOpPositie(Positie positie) {
        gameController.verwijderCel(positie);
    }

}
