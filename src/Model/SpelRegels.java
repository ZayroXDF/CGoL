package Model;

//interface spelregels
//Contract/afspraak voor levensregels
//bepaalt welke methode elke regelklasse moet hebben
public interface SpelRegels {

    //Methode overleeft
    //Bepaalt of een levende cel blijft leven op basis van het aantal buren
    boolean overleeft(int aantalBuren);

    //Methode overleeft
    //Bepaalt of een nieuwe cel van dit type ontstaat op basis van buren van hetzelfde type
    boolean wordtGeboren(int aantalBurenvanZelfdeType);
}
