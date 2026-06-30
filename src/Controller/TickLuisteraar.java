package Controller;

//Observer pattern
//Spreekt af dat een klasse kan reageren op een tick van de GameClock
public interface TickLuisteraar {

    //Methode bijTick
    //Wordt aangeroepen wanneer de GameClock een nieuwe maakt
    void bijTick (long tickNummer);
}
