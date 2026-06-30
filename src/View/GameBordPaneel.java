package View;

import Controller.InvoerController;
import Model.Cel;
import Model.CelType;
import Model.GameBord;
import Model.Positie;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

//klasse GameBordPaneel
//Toont het GameBord op het scherm
public class GameBordPaneel extends JPanel {

    //Attribuut gameBord
    //Bewaart het GameBord dat getekend moet worden
    private GameBord gameBord;

    //Attribuut celGrootte
    //Bewaart hoeveel pixels breed/hoog een cel is
    private int celGrootte;

    //Attribuut zichtbareRij
    //Bewaart vanaf welke rij het paneel begint met tekenen
    private int zichtbareRij;

    //Attribuut zichtbareKolom
    //Bewaart vanaf welke kolom het paneel begint met tekenen
    private int zichtbareKolom;

    //Attribuut invoerController
    //Verwerkt muisklikken op het bord
    private InvoerController invoerController;

    //Constructor voor test
    //Maakt een paneel voor een GameBord
    public GameBordPaneel(GameBord gameBord) {
        this(gameBord, null);
    }

    //Constructor GameBordPaneel
    //Maakt een paneel voor een GameBord
    public GameBordPaneel(GameBord gameBord, InvoerController invoerController) {
        this.gameBord = gameBord;
        this.invoerController = invoerController;
        this.celGrootte = 20;
        this.zichtbareRij = gameBord.getHoogte() / 2;
        this.zichtbareKolom = gameBord.getBreedte() / 2;

        koppelMuisKlik();
        koppelScrollen();
        koppelToetsen();
    }

    //Methode koppelMuisKLik
    //Koppelt klikken op het paneel aan cellen plaatsten
    private void koppelMuisKlik() {

        if(invoerController == null) {
            return;
        }

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                requestFocusInWindow();

                Positie positie = schermNaarPositie(event.getX(), event.getY());

                if(event.getButton() == MouseEvent.BUTTON3) {
                    invoerController.verwijderCelOpPositie(positie);
                }
                else {
                    invoerController.plaatsCelOpPositie(positie);
                }
            }
        });
    }

    //Methode koppelToetsen
    //Verschuift het zichtbare deel van het bord met de toetsenbord pijltes
    private void koppelToetsen() {
        setFocusable(true);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent event) {
                if(event.getKeyCode() == KeyEvent.VK_UP) {
                    zichtbareRij--;
                }
                if(event.getKeyCode() == KeyEvent.VK_DOWN) {
                    zichtbareRij++;
                }
                if(event.getKeyCode() == KeyEvent.VK_LEFT) {
                    zichtbareKolom--;
                }
                if(event.getKeyCode() == KeyEvent.VK_RIGHT) {
                    zichtbareKolom++;
                }

                begrensZichtbaarGebied();
                repaint();
            }
        });
    }

    //Methode koppelScrollen
    //Verschuift het zichtbare deel van het bord met het scrollwiel
    private void koppelScrollen() {
        addMouseWheelListener(new MouseWheelListener() {
            @Override
            public void mouseWheelMoved(MouseWheelEvent event) {

                if(zichtbareRij < 0) {
                    zichtbareRij = 0;
                }

                zichtbareRij += event.getWheelRotation();
                begrensZichtbaarGebied();
                repaint();
            }
        });
    }

    //Methode paintComponent
    //Wordt automatisch aangeroepen wanneer het paneel opnieuw getekend moet worden
    @Override
    public void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        tekenComponent(graphics);
    }

    //Methode tekenComponent
    //Tekent later het grid en de levende cellen
    private void tekenComponent(Graphics graphics) {

        //Wit achtergrond paneel
        graphics.setColor(Color.WHITE);
        graphics.fillRect(0, 0, getWidth(), getHeight());

        //Loop: alle levende cellen afgaan
        //Tekent elk levende cel op de juiste plek
        for(Cel cel : gameBord.geefLevendeCellen()) {

            Positie positie = cel.getPositie();

            //Variable x
            //Rekent kolom om naar pixels
            int x = (positie.getKolom() - zichtbareKolom) * celGrootte;

            //variable y
            //Rekent rij om naar pixels
            int y = (positie.getRij() - zichtbareRij) * celGrootte;

            //Controle celtype
            //Conway-cellen groen maken, Alternatieve-cellen blauw maken
            if(cel.getCelType() == CelType.CONWAY) {
                graphics.setColor(Color.GREEN);
            }
            else {
                graphics.setColor(Color.BLUE);
            }

            //Methode aanroep fillRect
            //Tekent de levende cel als vierkant op het scherm
            graphics.fillRect(x, y, celGrootte, celGrootte);
        }

        //Gridlijnen
        //tekent verticale en horizontale lijnen over het paneel
        graphics.setColor(Color.LIGHT_GRAY);

        //Verticale lijnen
        for(int x = 0; x <= getWidth(); x += celGrootte) {
            graphics.drawLine(x, 0, x, getHeight());
        }

        //Horizontale lijnen
        for(int y = 0; y <= getHeight(); y += celGrootte) {
            graphics.drawLine(0, y, getWidth(), y);
        }

    }

    //Methode schermNaarPositie
    //Zet schermcoördinaten om naar een positie op het GameBord
    public Positie schermNaarPositie(int x, int y) {
        int kolom = zichtbareKolom + x / celGrootte;
        int rij = zichtbareRij + y / celGrootte;

        return new Positie(rij, kolom);
    }

    //Methode begrensZichtbaarGebied
    //Voorkomt dat je buiten GameBord scrolt
    public void begrensZichtbaarGebied() {
        int zichtbareRijenAantal = getHeight() /  celGrootte;
        int zichtbareKolommenAantal = getWidth() /  celGrootte;

        int maximaleRij = gameBord.getHoogte() - zichtbareRijenAantal;
        int maximaleKolom = gameBord.getBreedte() - zichtbareKolommenAantal;

        if(maximaleRij < 0) {
            maximaleRij = 0;
        }

        if(maximaleKolom < 0) {
            maximaleKolom = 0;
        }

        if(zichtbareRij < 0) {
            zichtbareRij = 0;
        }

        if(zichtbareKolom < 0) {
            zichtbareKolom = 0;
        }

        if(zichtbareRij > maximaleRij) {
            zichtbareRij = maximaleRij;
        }

        if(zichtbareKolom > maximaleKolom) {
            zichtbareKolom = maximaleKolom;
        }
    }


}
