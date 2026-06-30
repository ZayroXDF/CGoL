package Model;

//klasse Cel
//Cel is 1 vakje is het spel
public class Cel {

    //Attribuut = positie. Klasse = Positie
    //Bewaart waar de cel op het bord staat
    private Positie positie;

    //Attribuut = celType. Klasse = celType
    //Bewaart welk soort type cel het is
    private  CelType celType;

    //Contructor
    //Maakt object aan. Maakt een cel aan met positie en celtype
    public Cel(Positie positie, CelType celType) {
        this.positie = positie;
        this.celType = celType;
    }

    //Getter
    //Geeft waarde positie van de cel terug
    public Positie getPositie() {
        return positie;
    }

    //Getter
    //Geeft waarde celtype van de cel terug
    public CelType getCelType() {
        return celType;
    }
}
