package Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//Klasse AlternatieveRegelsTest
//Controleert of AlternatieveRegels los van de rest goed werkt
public class AlternatieveRegelsTest {

    //Testmethode alternatieveCelOverleeftBijTweeBuren
    //Controleert dat een Alternatieve-cel overleeft bij 2 buren
    @Test
    public void alternatieveCelOverleeftBijTweeBuren() {
        AlternatieveRegels regels = new AlternatieveRegels();

        assertTrue(regels.overleeft(2));
    }

    //Testmethode alternatieveCelOverleeftBijDrieBuren
    //Controleert dat een Alternatieve-cel overleeft bij 3 buren
    @Test
    public void alternatieveCelOverleeftBijDrieBuren() {
        AlternatieveRegels regels = new AlternatieveRegels();

        assertTrue(regels.overleeft(3));
    }

    //Testmethode alternatieveCelOverleeftBijVierBuren
    //Controleert dat een Alternatieve-cel overleeft bij 4 buren
    @Test
    public void alternatieveCelOverleeftBijVierBuren() {
        AlternatieveRegels regels = new AlternatieveRegels();

        assertTrue(regels.overleeft(4));
    }

    //Testmethode alternatieveCelSterftBijEenBuur
    //Controleert dat een alternatieve-cel sterft bij minder dan 2 buren
    @Test
    public void alternatieveCelSterftBijEenBuur() {
        AlternatieveRegels regels = new AlternatieveRegels();

        assertFalse(regels.overleeft(1));
    }

    //Testmethode alternatieveCelSterftBijVijfBuren
    //Controleert dat een alternatieve-cel sterft bij meer dan 5 buren
    @Test
    public void alternatieveCelSterftBijVijfBuren() {
        AlternatieveRegels regels = new AlternatieveRegels();

        assertFalse(regels.overleeft(5));
    }

    //Testmethode alternatieveCelWordtGeborenBijVierBuren
    //Controleert dat een alternatieve-cel wordt geboren bij precies 4 buren van hetzelfde type
    @Test
    public void alternatieveCelWordtGeborenBijVierBuren() {
        AlternatieveRegels regels = new AlternatieveRegels();

        assertTrue(regels.wordtGeboren(4));
    }

    //Testmethode alternatieveCelWordtNietGeborenBijDrieBuren
    //Controleert dat een alternatieve-cel niet wordt geboren bij 3 buren
    @Test
    public void alternatieveCelWordtNietGeborenBijDrieBuren() {
        AlternatieveRegels regels = new AlternatieveRegels();

        assertFalse(regels.wordtGeboren(3));
    }


}
