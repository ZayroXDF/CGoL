package Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//Klasse ConwayRegelsTest
//Controleert of ConwayRegels los van de rest goed werkt
public class ConwayRegelsTest {

    //Testmethode conwayCelOverleeftBijTweeBuren
    //Controleert of een conway-cel overleeft bij 2 buren
    @Test
    public void conwayCelOverleeftBijTweeBuren() {
        ConwayRegels regels = new ConwayRegels();

        assertTrue(regels.overleeft(2));

    }

    //Testmethode conwayCelWordtGeborenBijDrieBuren
    //Controleert dat een conway-cel geboren wordt bij precies 3 buren
    @Test
    public void conwayCelWordtGeborenBijDrieBuren() {
        ConwayRegels regels = new ConwayRegels();

        assertTrue(regels.wordtGeboren(3));
    }

    //Testmethode conwayCelSterftBijEenBuur
    //Controleert dat een Conway-cel sterft bij minder dan 2 buren
    @Test
    public void conwayCelSterftBijEenBuur() {
        ConwayRegels regels = new ConwayRegels();

        assertFalse(regels.overleeft(1));
    }

    //testmethode conwayCelSterftBijVierBuren
    //Controleert dat een conway-cel sterft bij meer dan 3 buren
    @Test
    public void conwayCelSterftBijVierBuren() {
        ConwayRegels regels = new ConwayRegels();

        assertFalse(regels.overleeft(4));
    }

}
