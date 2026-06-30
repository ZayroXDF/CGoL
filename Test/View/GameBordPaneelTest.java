package View;

import Model.GameBord;
import Model.Positie;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//Klasse GameBordPaneelTest
//Controleert of schermcoördinaten goed worden omgerekend naar bordposities
public class GameBordPaneelTest {

    //Testmethode schermNaarPositieZetPixelsOmNaarBordPositie
    //Controleert dat x/y pixels worden omgerekend naar rij/kolom
    @Test
    public void schermNaarPositieZetPixelsOmNaarBordPositie() {
        GameBord bord = new GameBord(1000, 1000);
        GameBordPaneel paneel = new GameBordPaneel(bord);

        Positie positie = paneel.schermNaarPositie(45, 70);

        assertEquals(503, positie.getRij());
        assertEquals(502,  positie.getKolom());
    }

}
