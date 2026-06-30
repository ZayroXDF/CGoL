package View;

import javax.swing.*;
import java.awt.*;

//Klasse statistiekPaneel
//Toont ticknummer en aantal cellen
public class StatistiekPaneel extends JPanel {

    //Attribuut tickLabel
    //Toont het huidige ticknummer
    private JLabel ticklabel;

    //Attribuut conwayLabel
    //Toont hoeveel Conway-cellen leven
    private JLabel conwayLabel;

    //Attribuut alternatiefLabel
    //Toont hoeveel Alternatieve cellen leven
    private JLabel alternatiefLabel;

    private JLabel snelheidLabel;

    public StatistiekPaneel() {
        setLayout(new GridLayout(1, 4));

        ticklabel = new JLabel("Ticks: 0");
        conwayLabel = new JLabel("Conway: 0");
        alternatiefLabel = new JLabel("Alternatief: 0");
        snelheidLabel = new JLabel("Snelheid: 1000 ms");

        add(ticklabel);
        add(conwayLabel);
        add(alternatiefLabel);
        add(snelheidLabel);
    }

    //Methode toonTickNummer
    //Toont het huidige ticknummer
    public void toonTickNummer(long tickNummer) {
        ticklabel.setText("Ticks: " + tickNummer);
    }

    //Methode toonAantalConway
    //Toont hoeveel Conway-cellen er leven
    public void  toonConwayNummer(int aantal) {
        conwayLabel.setText("Conway: " + aantal);
    }

    //Methode toonAlternatiefNummer
    //Toont hoeveel Alternatieve cellen er leven
    public void  toonAlternatiefNummer(int aantal) {
        alternatiefLabel.setText("Alternatief: " + aantal);
    }

    public void toonSnelheid(int vertraging) {
        snelheidLabel.setText("Snelheid: " + vertraging + " ms");
    }

}
