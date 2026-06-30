package Controller;

import Model.CelType;
import Model.GameBord;
import Model.Positie;
import View.Hoofdscherm;

//Klasse GameController
//verbindt GameBord en GameClock
public class GameController implements  TickLuisteraar {

    //Attribuut gameBord
    //Bewaart het speelveld
    private GameBord gameBord;

    //Attribuut gameClock
    //Bewaart de klok die ticks uitstuurt
    private GameClock gameClock;

    //Attribuut Hoofdscherm
    //Bewaart het hoofdscherm zodat de controller de GUI kan verversen
    private Hoofdscherm hoofdscherm;

    //Constructor GameController
    //Maakt een controller met een bord en klok
    public GameController(GameBord gameBord, GameClock gameClock) {
        this.gameBord = gameBord;
        this.gameClock = gameClock;

        //Observer pattern
        //GameController luistert naar ticks van de GameClock
        this.gameClock.voegLuisteraarToe(this);

    }

    //Methode bijTick
    //Berekent bij elke tick een nieuwe generatie
    @Override
    public void bijTick(long tickNummer) {
        gameBord.berekenVolgendeGeneratie();
        verversScherm();
    }

    //Methode plaatsCel
    //Geeft de opdracht door aan het GameBord
    public void plaatsCel(Positie positie, CelType celType) {
        gameBord.voegCelToe(positie, celType);
        verversScherm();
    }

    //Methode verwijderCel
    //Geeft de opdracht door aan het GameBord
    public void verwijderCel(Positie positie) {
        gameBord.verwijderCel(positie);
        verversScherm();
    }

    //Methode startSimulatie
    //Start de GameClock
    public void startSimulatie() {
        gameClock.start();
        verversScherm();
    }

    //Methode pauzeerSimulatie
    //Pauzeert de GameClock
    public void pauzeerSimulatie() {
        gameClock.pauzeer();
        verversScherm();
    }

    //Methode hervatSimulatie
    //Hervat de GameClock
    public void hervatSimulatie() {
        gameClock.hervat();
        verversScherm();
    }

    //Methode resetSimulatie
    //Reset de GameClock en maakt GameBord leeg
    public void resetSimulatie() {
        gameBord.maakLeeg();
        gameClock.reset();
        verversScherm();
    }

    //Methode versnelSimulatie
    //Geeft opdracht aan GameClock om sneller te gaan
    public void versnelSimulatie() {
        gameClock.versnel();
        verversScherm();
    }

    //Methode vertraagSimulatie
    //Geeft opdracht aan GameClock om langzamer te gaan
    public void vertraagSimulatie() {
        gameClock.vertraag();
        verversScherm();
    }

    //Methode setHoofdscherm
    //Geeft de controller toegang tot het hoofdscherm
    public void setHoofdscherm(Hoofdscherm hoofdscherm) {
        this.hoofdscherm = hoofdscherm;
    }

    //Methode verversScherm
    //Vraagt het hoofdscherm om te verversen als het bestaat
    private void verversScherm() {
        if(hoofdscherm != null) {
            hoofdscherm.ververs();
        }
    }

}
