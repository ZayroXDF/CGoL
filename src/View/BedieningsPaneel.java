package View;

import javax.swing.*;
import java.awt.*;
import Controller.GameController;
import Controller.InvoerController;
import Model.CelType;

import static java.awt.AWTEventMulticaster.add;

//Klasse BedieningsPaneel
//Toont knoppen waarmee de gebruiker de simulatie bestuurt
public class BedieningsPaneel extends JPanel {

    //Attribuut startKnop
    //Bewaart de knop om de simulatie te starten
    private JButton startKnop;

    //Attribuut pauzeKnop
    //Bewaart de knop om de simulatie te pauzeren
    private JButton pauzeKnop;

    //Attribuut hervatKnop
    //Bewaart de knop om de simulatie te hervatten
    private JButton hervatKnop;

    //Attribuut resetKnop
    //Bewaart de knop om de simulatie te resetten
    private JButton resetKnop;

    //Attribuut snellerKnop
    //Bewaart de knop om de simulatie te versnellen
    private JButton snellerKnop;

    //Attribuut langzamerKnop
    //Bewaart de knop om de simulatie te vertragen
    private JButton langzamerKnop;

    //Attribuut gameController
    //Voert de acties uit wanneer op knoppen wordt geklikt
    private GameController gameController;

    //Attribuut invoerController
    //Onthoudt welk celtype gekozen wordt om te plaatsen
    private InvoerController invoerController;

    private JButton conwayKnop;
    private JButton alternatiefKnop;

    //Constructor BedieningsPaneel
    //Maakt het bedieningspaneel met alle knoppen erin
    public BedieningsPaneel(GameController gameController, InvoerController invoerController) {
        this.gameController = gameController;
        this.invoerController = invoerController;

        conwayKnop = new JButton("Conway");
        alternatiefKnop = new JButton("Alternatief");

        setLayout(new FlowLayout());

        startKnop = new JButton("Start");
        pauzeKnop = new JButton("Pauze");
        hervatKnop = new JButton("Hervat");
        resetKnop = new JButton("Reset");
        snellerKnop = new JButton("Sneller");
        langzamerKnop = new JButton("Langzamer");

        add(startKnop);
        add(pauzeKnop);
        add(hervatKnop);
        add(resetKnop);
        add(snellerKnop);
        add(langzamerKnop);

        add(conwayKnop);
        add(alternatiefKnop);

        koppelKnoppen();
    }

    //Methode koppelKnoppen
    //Koppelt elke knop aan een methode van GameController
    public void koppelKnoppen() {
        startKnop.addActionListener(e -> gameController.startSimulatie());
        pauzeKnop.addActionListener(e -> gameController.pauzeerSimulatie());
        hervatKnop.addActionListener(e -> gameController.hervatSimulatie());
        resetKnop.addActionListener(e -> gameController.resetSimulatie());
        snellerKnop.addActionListener(e -> gameController.versnelSimulatie());
        langzamerKnop.addActionListener(e -> gameController.vertraagSimulatie());

        conwayKnop.addActionListener(e -> invoerController.verwerkCelTypeKeuze(CelType.CONWAY));
        alternatiefKnop.addActionListener(e -> invoerController.verwerkCelTypeKeuze(CelType.ALTERNATIEF));

    }

}
