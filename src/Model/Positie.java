package Model;

import java.util.Objects;

//Klasse positie
//Posities van de cellen
public class Positie {

    //Attribuut = rij. Datatype = int
    //Bewaart de rij positie van de cel
    private int rij;

    //Attribuut = kolom. Datatype = int
    //Bewaart de kolom positie van de cel
    private int kolom;

    //Constructor
    //Maakt object aan. Maakt een positie met rij en kolom
    public Positie(int rij, int kolom) {
        this.rij = rij;
        this.kolom = kolom;
    }

    //Getter
    //Geeft waarde van rij terug
    public int getRij() {
        return rij;
    }

    //Getter
    //Geeft waarde van kolom terug
    public int getKolom() {
        return kolom;
    }

    //Methode equals
    //Objecten vergelijken op inhoud
    //Controleert of twee Positie-objecten dezelfde rij en kolom hebben
    @Override
    public boolean equals(Object object) {
        if(this == object) {
            return true;
        }

        if(!(object instanceof Positie anderePositie)) {
            return false;
        }

        return rij == anderePositie.rij && kolom == anderePositie.kolom;
    }

    //Methode hashCode
    //Unieke hash voor gebruik in HashMap
    //Zorgt dat Positie goed gebruikt kan worden als sleutel in een Map
    @Override
    public int hashCode() {
        return Objects.hash(rij, kolom);
    }
}
