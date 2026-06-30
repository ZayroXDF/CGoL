package Model;

//Klasse ConwayRegels
//Bepaalt overleving en geboorte voor Conway-cellen
public class ConwayRegels implements SpelRegels{

    //methode overleeft
    //Conway-cel blijft leven bij 2 of 3 buren
    @Override
    public boolean overleeft(int aantalBuren) {
        return aantalBuren == 2 || aantalBuren == 3;
    }

    //Methode wordtGeboren
    //Conway-cel wordt geboren bij precies 3 Conway-buren
    @Override
    public boolean wordtGeboren(int aantalBurenvanZelfdeType) {
        return aantalBurenvanZelfdeType == 3;
    }
}
