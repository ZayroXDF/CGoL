package View;

import Controller.GameClock;
import Model.CelType;
import Model.GameBord;

import javax.swing.*;
import java.awt.*;

//klasse Hoofdscherm
//Toont de GUI van het spel
public class Hoofdscherm extends JFrame {

    //Attribuut gameBordPaneel
    //Bewaart het paneel waarop het bord wordt getekend
    private GameBordPaneel gameBordPaneel;

    //Attribuut BedieningsPaneel
    //Bewaart het bedienigspaneel met alle knoppen
    private BedieningsPaneel bedieningsPaneel;

    //Attribuut statistiekPaneel
    //Bewaart het statistiekenpaneel met alle waarde
    private StatistiekPaneel statistiekPaneel;

    //Attribuut gameBord
    //
    private GameBord gameBord;

    //Attribuut gameClock
    //
    private GameClock gameClock;


    //Constructor Hoofdscherm
    //Maakt het Hoofdscherm aan met een GameBordPaneel
    public Hoofdscherm(GameBordPaneel gameBordPaneel,
                       BedieningsPaneel bedieningsPaneel,
                       StatistiekPaneel statistiekPaneel,
                       GameBord gameBord,
                       GameClock gameClock) {

        this.gameBordPaneel = gameBordPaneel;
        this.bedieningsPaneel = bedieningsPaneel;
        this.statistiekPaneel = statistiekPaneel;
        this.gameBord = gameBord;
        this.gameClock = gameClock;

        setTitle("Conway's Game of Life++");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(gameBordPaneel, BorderLayout.CENTER);
        add(bedieningsPaneel, BorderLayout.SOUTH);
        add(statistiekPaneel, BorderLayout.NORTH);

        ververs();
    }

    //Methode toonScherm
    //Maakt het Hoofdscherm zichtbaar
    public void toonScherm() {
        setVisible(true);
    }

    //Methode ververs
    //Vraagt het bordpaneel om opnieuw te tekenen
    public void ververs() {
        gameBordPaneel.repaint();

        statistiekPaneel.toonTickNummer(gameClock.getTickNummer());
        statistiekPaneel.toonConwayNummer(gameBord.telCellenVanType(CelType.CONWAY));
        statistiekPaneel.toonAlternatiefNummer(gameBord.telCellenVanType(CelType.ALTERNATIEF));
        statistiekPaneel.toonSnelheid(gameClock.getVertraging());
    }
}
