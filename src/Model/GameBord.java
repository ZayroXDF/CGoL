package Model;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

//Klasse GameBord
//Bewaart de grootte van het bord, de levende cellen en de regels per celtype
public class GameBord {

    //Attribuut breedte
    //Bewaart de breedte van het gamebord
    private int breedte;

    //Attribuut hoogte
    //Bewaart de hoogte van het gamebord
    private int hoogte;

    //Attribuut levendeCellen
    //Map is verzameling van sleutel-waarde paren.
    //Sleutel = Positie. Waarde = Cel
    //Bewaart alleen de levende cellen
    private Map<Positie, Cel> levendeCellen;

    //Attribuut regelsPerType
    //Strategy pattern
    //Koppelt elk CelType aan zijn eigen spelregels
    private Map<CelType, SpelRegels> regelsPerType;

    //Constructor
    //Maakt object aan. Maakt een nieuw GameBord met een breedte en hoogte
    public GameBord(int breedte, int hoogte) {
        this.breedte = breedte;
        this.hoogte = hoogte;

        //Maakt een lege map voor levende cellen
        //In het begin staan er nog geen cellen op het bord
        this.levendeCellen = new HashMap<>();

        //Maakt een map waarin elk celtype zijn eigen regels krijgt
        this.regelsPerType = new HashMap<>();

        //Koppelt Conway-cellen aan ConwayRegels
        this.regelsPerType.put(CelType.CONWAY, new ConwayRegels());

        //Koppelt alternatieve cellen aan AlternatieveRegels
        this.regelsPerType.put(CelType.ALTERNATIEF, new AlternatieveRegels());
    }

    //Methode voegCelToe
    //Maakt een nieuwe levende cel aan en bewaart die op de gegeven positie
    public void voegCelToe(Positie positie, CelType celType) {
        if(isBinnenBord(positie)) {
            Cel cel = new Cel(positie, celType);
            levendeCellen.put(positie, cel);
        }

    }

    //Methode verwijderCel
    //Haalt de levende cel weg van deze positie
    public void verwijderCel(Positie positie) {
        levendeCellen.remove(positie);
    }

    //Methode geefCel
    //Geeft de cel terug op deze positie, of null als daar geen levende cel staat
    public Cel geefCel(Positie positie) {
        return levendeCellen.get(positie);
    }

    //Methode maakLeeg
    //Verwijder alle cellen van het bord
    public void maakLeeg() {
        levendeCellen.clear();
    }

    //Methode telBuren
    //Telt hoeveel levende cellen rondom een positie staan
    public int telBuren(Positie positie) {

        //Variable aantalBuren
        //Houdt bij hoeveel levende buren gevonden zijn
        int aantalBuren = 0;

        //Buitenste loop
        //Kijkt naar rij boven, dezelfde rij en de rij onder de positie
        for(int rijVerschil = -1; rijVerschil <= 1; rijVerschil++) {

            //Binnenste loop
            //Kijkt naar de kolom links, dezelde kolom en de kolom rechts
            for(int kolomVerschil = -1; kolomVerschil <= 1; kolomVerschil++) {

                //Controle, huidige cel overslaan
                //Zorgt dat de positie zelf niet als buur wordt meegeteld
                if(rijVerschil == 0 && kolomVerschil == 0) {
                    continue;
                }

                //Variable buurRij
                //Berekent de rij van een omliggende positie
                int buurRij = positie.getRij() + rijVerschil;

                //Variable buurKolom
                //Berekent de kolom van een omliggende positie
                int buurKolom = positie.getKolom() + kolomVerschil;

                //Object buurPositie
                //Maakt een positie-object voor de buurplek
                Positie buurPositie = new Positie(buurRij, buurKolom);

                //Controle, levende cel staat op deze positie
                //Verhoogt de teller als er op een buurPositie een levende cel staat
                if(levendeCellen.containsKey(buurPositie)) {
                    aantalBuren++;
                }
            }
        }

        //Resultaat teruggeven
        //Geeft het aantal levende buren terug
        return aantalBuren;

    }

    //Methode telBurenVanType
    //Telt hoeveel buren rondom een positie hetzelfde gevraagde celtype hebben
    public int telBurenVanType(Positie positie,  CelType celType) {

        //Variable aantalBuren
        //Houdt bij hoeveel buren van dit type gevonden zijn
        int aantalBuren = 0;

        //Buitenste loop
        //Kijkt naar de rij boven, dezelfde rij en de rij onder de positie
        for(int rijVerschil = -1; rijVerschil <= 1; rijVerschil++) {

            //Binnenste loop
            //Kijkt naar de kolom links, dezelfde kolom en de kolom rechts
            for(int kolomVerschil = -1;  kolomVerschil <= 1; kolomVerschil++) {

                if(rijVerschil == 0 && kolomVerschil == 0) {
                    continue;
                }

                int buurRij = positie.getRij() + rijVerschil;
                int buurKolom = positie.getKolom() + kolomVerschil;
                Positie buurPositie = new Positie(buurRij, buurKolom);

                //Variable buurCel
                //Vraagt de cel op die op de buurPositie staat
                Cel buurCel = levendeCellen.get(buurPositie);

                //Controle, type controleren
                //Telt alleen mee als er een cel staat en het type overeenkomt
                if(buurCel != null && buurCel.getCelType() == celType) {
                    aantalBuren++;
                }
            }
        }

        return aantalBuren;
    }

    //Methode isBinnenBord
    //Controleert of een positie binnen de breedte en hoogte van het gameBord valt
    private boolean isBinnenBord(Positie positie) {
        return positie.getRij() >= 0
                && positie.getRij() < hoogte
                && positie.getKolom() >= 0
                && positie.getKolom() < breedte;
    }

    //Methode berekenVolgendeGeneratie
    //Berekent welke cellen in de volgende generatie leven
    public void berekenVolgendeGeneratie() {

        //Variable nieuweLevendeCellen
        //Bewaart de cellen die in de volgende generatie leven
        Map<Positie, Cel> nieuweLevendeCellen = new HashMap<>();

        //Loop alle huidige levende cellen controleren
        //Kijkt welke bestaande cellen blijven leven
        for(Cel cel : levendeCellen.values()) {
            Positie positie = cel.getPositie();
            CelType celType = cel.getCelType();

            int aantalBuren = telBuren(positie);

            SpelRegels regels = regelsPerType.get(celType);

            if(regels.overleeft(aantalBuren)) {
                nieuweLevendeCellen.put(positie, cel);
            }
        }

        //Loop alle levende cellen opnieuw bekijken
        //Kijkt rond bestaande cellen of op lege plekken nieuwe cellen onstaan
        for(Cel cel : levendeCellen.values()) {
            Positie positie = cel.getPositie();

            for(int rijVerschil = -1; rijVerschil <= 1; rijVerschil++) {

                for(int kolomVerschil = -1; kolomVerschil <= 1; kolomVerschil++) {

                    if(rijVerschil ==0 && kolomVerschil ==0) {
                        continue;
                    }

                    Positie buurPositie = new Positie(
                            positie.getRij() + rijVerschil,
                            positie.getKolom() + kolomVerschil
                    );

                    if(!isBinnenBord(buurPositie)) {
                        continue;
                    }

                    if(levendeCellen.containsKey(buurPositie)) {
                        continue;
                    }

                    int conwayBuren = telBurenVanType(buurPositie, CelType.CONWAY);
                    int alternatieveBuren = telBurenVanType(buurPositie, CelType.ALTERNATIEF);

                    if(regelsPerType.get(CelType.CONWAY).wordtGeboren(conwayBuren)) {
                        nieuweLevendeCellen.put(buurPositie, new Cel(buurPositie, CelType.CONWAY));
                    }
                    else if(regelsPerType.get(CelType.ALTERNATIEF).wordtGeboren(alternatieveBuren)) {
                        nieuweLevendeCellen.put(buurPositie, new Cel(buurPositie, CelType.ALTERNATIEF));
                    }
                }
            }
        }

        //Vervangen van de oude generatie
        //Maakt de nieuw berekende cellen de huidige levende cellen
        levendeCellen = nieuweLevendeCellen;
    }

    //Getter
    //Geeft de breedte van het gamebord terug
    public int getBreedte() {
        return breedte;
    }

    //Getter
    //Geeft de hoogte van het gamebord terug
    public int getHoogte() {
        return hoogte;
    }

    //Methode geefLevendeCellen
    //Geeft alle levende cellen terug, zodat de View ze kan tekenen
    //unmodifiableCollection = encapsulation. niet van buitenaf kunnen aanpassen
    public Collection<Cel> geefLevendeCellen() {
        return Collections.unmodifiableCollection(levendeCellen.values());
    }

    //Methode telCellenVanType
    //Telt hoeveel levende cellen er van een bepaald soort type zijn
    public int telCellenVanType(CelType celType) {
        int aantal = 0;

        for(Cel cel : levendeCellen.values()) {
            if(cel.getCelType() == celType) {
                aantal++;
            }
        }

        return aantal;
    }




}
