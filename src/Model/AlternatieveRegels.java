package Model;

//Klasse AlternatieveRegels
//Bepaalt overleving en geboorte voor Alternatieve-cellen
public class AlternatieveRegels implements SpelRegels {

    //Methode overleeft
    //Alternatieve-cel blijft leven bij 2 of 3 of 4 buren
    @Override
    public boolean overleeft(int aantalBuren) {
        return aantalBuren == 2 || aantalBuren == 3 || aantalBuren == 4;
    }

    //Methode wordtGeboren
    //Alternatieve-cel wordt geboren bij 4 buren
    @Override
    public boolean wordtGeboren(int aantalBurenvanZelfdeType) {
        return aantalBurenvanZelfdeType == 4;
    }
}
