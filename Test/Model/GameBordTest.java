package Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//Klasse GameBordTest
//Controleert of cellen toevoegen, verwijderen en tellen goed werkt
public class GameBordTest {

    //Testmethode voegCelToePlaatsCelOpBord
    //Controleert dat een geplaatste cel teruggevonden kan worden
    @Test
    public void voegCelToePlaatsCelOpBord() {
        GameBord bord = new GameBord(10, 10);
        Positie positie = new Positie(5, 5);

        bord.voegCelToe(positie, CelType.CONWAY);

        Cel cel = bord.geefCel(positie);

        assertNotNull(cel);
        assertEquals(CelType.CONWAY, cel.getCelType());
    }

    //Testmethode verwijderCelHaaltCelVanBord
    //Controleert dat een verwijderde cel niet meer op het bord staat
    @Test
    public void verwijderCelHaaltCelVanBord() {
        GameBord bord = new GameBord(10, 10);
        Positie positie = new Positie(5, 5);

        bord.voegCelToe(positie, CelType.CONWAY);
        bord.verwijderCel(positie);

        assertNull(bord.geefCel(positie));
    }

    //Testmethode telBurenTeltAlleLevendeBuren
    //Controleert dat alle levende buren rondom een positie worden geteld
    @Test
    public void telBurenTeltAlleLevendeBuren() {
        GameBord bord = new GameBord(10, 10);
        Positie midden = new Positie(5, 5);

        bord.voegCelToe(new Positie(4, 5), CelType.CONWAY);
        bord.voegCelToe(new Positie(5, 4), CelType.CONWAY);
        bord.voegCelToe(new Positie(6, 5), CelType.CONWAY);

        assertEquals(3,  bord.telBuren(midden));
    }

    //Testmethode teltBurenVanTypeTeltAlleenGevraagdType
    //Controleert dat alleen buren van het gekozen celtype worden geteld
    @Test
    public void teltBurenVanTypeTeltAlleenGevraagdType() {
        GameBord bord = new GameBord(10, 10);
        Positie midden = new Positie(5, 5);

        bord.voegCelToe(new Positie(4, 5), CelType.CONWAY);
        bord.voegCelToe(new Positie(5, 4), CelType.CONWAY);
        bord.voegCelToe(new Positie(6, 5), CelType.ALTERNATIEF);

        assertEquals(2, bord.telBurenVanType(midden, CelType.CONWAY));
        assertEquals(1, bord.telBurenVanType(midden, CelType.ALTERNATIEF));

    }

    //TestMethode berekenVolgendeGeneratieMaaktConwayCelBijDrieConwayBuren
    //Controleert dat een lege positie een Conway-cel krijgt bij precies 3 Conway-buren
    @Test
    public void berekenVolgendeGeneratieMaaktConwayCelBijDrieConwayBuren() {
        GameBord bord = new GameBord(10, 10);
        Positie midden = new Positie(5, 5);

        bord.voegCelToe(new Positie(4, 5), CelType.CONWAY);
        bord.voegCelToe(new Positie(5, 4), CelType.CONWAY);
        bord.voegCelToe(new Positie(6, 5), CelType.CONWAY);

        bord.berekenVolgendeGeneratie();

        Cel geborenCel = bord.geefCel(midden);

        assertNotNull(geborenCel);
        assertEquals(CelType.CONWAY, geborenCel.getCelType());
    }

    //Testmethode berekenVolgendeGeneratieMaaktAlternatieveCelBijVierAlternatieveBuren
    //Contoleert dat een lege positie een Alternatieve-cel krijgt bij precies 4 buren
    @Test
    public void berekenVolgendeGeneratieMaaktAlternatieveCelBijVierAlternatieveBuren() {
        GameBord bord = new GameBord(10, 10);
        Positie midden = new Positie(5, 5);

        bord.voegCelToe(new Positie(4, 5), CelType.ALTERNATIEF);
        bord.voegCelToe(new Positie(5, 4), CelType.ALTERNATIEF);
        bord.voegCelToe(new Positie(6, 5), CelType.ALTERNATIEF);
        bord.voegCelToe(new Positie(5, 6), CelType.ALTERNATIEF);

        bord.berekenVolgendeGeneratie();

        Cel geborenCel = bord.geefCel(midden);

        assertNotNull(geborenCel);
        assertEquals(CelType.ALTERNATIEF, geborenCel.getCelType());
    }

    //Testmethode berekenVolgendeGeneratieLaatConwayCelOverlevenBijTweeBuren
    //Controleert dat een levende Conway-cel blijft leven bij 2 buren
    @Test
    public void berekenVolgendeGeneratieLaatConwayCelOverlevenBijTweeBuren() {
        GameBord bord = new GameBord(10, 10);
        Positie midden = new Positie(5, 5);

        bord.voegCelToe(midden, CelType.CONWAY);

        bord.voegCelToe(new Positie(4, 5), CelType.CONWAY);
        bord.voegCelToe(new Positie(5, 4), CelType.CONWAY);

        bord.berekenVolgendeGeneratie();

        Cel celNaGeneratie = bord.geefCel(midden);

        assertNotNull(celNaGeneratie);
        assertEquals(CelType.CONWAY, celNaGeneratie.getCelType());
    }

    //Testmethode berekenVolgendeGeneratieLaatConwayCelStervenBijEenBuur
    //Controleert dat een Conway-cel sterft bij minder dan 2 buren
    @Test
    public void berekenVolgendeGeneratieLaatConwayCelStervenBijEenBuur() {
        GameBord bord = new GameBord(10, 10);
        Positie midden = new Positie(5, 5);

        bord.voegCelToe(midden, CelType.CONWAY);

        bord.voegCelToe(new Positie(4, 5), CelType.CONWAY);

        bord.berekenVolgendeGeneratie();

        assertNull(bord.geefCel(midden));
    }

    //Testmethode berekenVolgendeGeneratieLaatConwayCelStervenBijVierBuren
    //Controleert dat een Conway-cel sterft bij meer dan 3 buren
    @Test
    public void berekenVolgendeGeneratieLaatConwayCelStervenBijVierBuren() {
        GameBord bord = new GameBord(10, 10);
        Positie midden = new Positie(5, 5);

        bord.voegCelToe(midden, CelType.CONWAY);

        bord.voegCelToe(new Positie(4, 5), CelType.CONWAY);
        bord.voegCelToe(new Positie(5, 4), CelType.CONWAY);
        bord.voegCelToe(new Positie(6, 5), CelType.CONWAY);
        bord.voegCelToe(new Positie(5, 6), CelType.CONWAY);

        bord.berekenVolgendeGeneratie();

        assertNull(bord.geefCel(midden));
    }

    //Testmethode berekenVolgendeGeneratieLaatAlternatieveCelOverlevenBijVierBuren
    //Controleert dat een Alternatieve cel blijft leven bij 4 buren
    @Test
    public void berekenVolgendeGeneratieLaatAlternatieveCelOverlevenBijVierBuren() {
        GameBord bord = new GameBord(10, 10);
        Positie midden = new Positie(5, 5);

        bord.voegCelToe(midden, CelType.ALTERNATIEF);

        bord.voegCelToe(new Positie(4, 5), CelType.ALTERNATIEF);
        bord.voegCelToe(new Positie(5, 4), CelType.ALTERNATIEF);
        bord.voegCelToe(new Positie(6, 5), CelType.ALTERNATIEF);
        bord.voegCelToe(new Positie(5, 6), CelType.ALTERNATIEF);

        bord.berekenVolgendeGeneratie();

        Cel celNaGeneratie = bord.geefCel(midden);

        assertNotNull(celNaGeneratie);
        assertEquals(CelType.ALTERNATIEF, celNaGeneratie.getCelType());
    }

    //Testmethode berekenVolgendeGeneratieLaatAlternatieveCelStervenBijEenBuur
    //Controleert dat een Alternatieve cel sterft bij minder dan 2 buren
    @Test
    public void berekenVolgendeGeneratieLaatAlternatieveCelStervenBijEenBuur() {
        GameBord bord = new GameBord(10, 10);
        Positie midden = new Positie(5, 5);

        bord.voegCelToe(midden, CelType.ALTERNATIEF);

        bord.voegCelToe(new Positie(4, 5), CelType.ALTERNATIEF);

        bord.berekenVolgendeGeneratie();

        assertNull(bord.geefCel(midden));
    }

    //Testmethode berekenVolgendeGeneratieLaatAlternatieveCelStervenBijVijfBuren
    //Controleert dat een Alternatieve cel sterft bij meer dan 4 buren
    @Test
    public void berekenVolgendeGeneratieLaatAlternatieveCelStervenBijVijfBuren() {
        GameBord bord = new GameBord(10, 10);
        Positie midden = new Positie(5, 5);

        bord.voegCelToe(midden, CelType.ALTERNATIEF);

        bord.voegCelToe(new Positie(4, 5), CelType.ALTERNATIEF);
        bord.voegCelToe(new Positie(5, 4), CelType.ALTERNATIEF);
        bord.voegCelToe(new Positie(5, 6), CelType.ALTERNATIEF);
        bord.voegCelToe(new Positie(6, 5), CelType.ALTERNATIEF);
        bord.voegCelToe(new Positie(4, 4), CelType.ALTERNATIEF);

        bord.berekenVolgendeGeneratie();

        assertNull(bord.geefCel(midden));
    }

}
