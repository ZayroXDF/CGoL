package Controller;

import java.util.ArrayList;
import java.util.List;
import javax.swing.Timer;

public class GameClock {

    //Attribuut = tickNummer
    //Bewaart hoeveel ticks er zijn geweest
    private long tickNummer;

    //Attribuut = vertraging
    //Bewaart hoeveel milliseconden tussen de ticks zit
    private int vertraging;

    //Attribuut = actief
    //Bewaart of de klok aan of gepauzeerd is
    private boolean actief;

    //Attribuut = luisteraars
    //Bewaart alle objecten die een tick willen ontvangen
    private List<TickLuisteraar> luisteraars;

    //Attribuut timer
    //Roept automatisch elke vertraging milliseconden een tick aan
    private Timer timer;

    //Constructor
    //maakt een nieuwe GameClock met standaardwaarden
    public GameClock() {
        this.tickNummer = 0;
        this.vertraging = 1000;
        this.actief = false;
        this.luisteraars = new ArrayList<>();
        this.timer = new Timer(vertraging, e -> genereerTick());
    }

    //Methode voegLuisteraarToe
    //Voegt een luisteraar toe die een tick wil ontvangen
    public void voegLuisteraarToe(TickLuisteraar luisteraar) {
        luisteraars.add(luisteraar);
    }

    //Methode verwijderLuisteraar
    //Verwijdert een luisteraar zodat deze geen ticks meer ontvangt
    public void verwijderLuisteraar(TickLuisteraar luisteraar) {
        luisteraars.remove(luisteraar);
    }

    //Methode genereerTick
    //Verhoogt het ticknummer en meldt alle luisteraars
    public void genereerTick() {

        //Verhoogt ticknummer met 1
        tickNummer++;

        //Observer pattern
        //Loop alle luisteraars afgaan
        //Stuurt het nieuwe ticknummer naar elke luisteraars
        for(TickLuisteraar luisteraar : luisteraars) {
            luisteraar.bijTick(tickNummer);
        }
    }

    //Getter
    //Geeft het huidige ticknummer terug
    public long getTickNummer() {
        return tickNummer;
    }

    //Methode tick
    //Voert 1 tick uit
    public void tick() {
        genereerTick();
    }

    //methode reset
    //Zet het ticknummer terug naar 0 en pauzeert de klok
    public void reset() {
        timer.stop();
        tickNummer = 0;
        actief = false;
    }

    //Methode start
    //Zet de klok actief
    public void start() {
        actief = true;
        timer.start();
    }

    //Methode pauzeer
    //Zet de klok op niet actief
    public void pauzeer() {
        actief = false;
        timer.stop();
    }

    //Methode hervat
    //Zet de klok weer actief
    public void hervat() {
        actief = true;
        timer.start();
    }

    //Getter
    //Geeft terug of de klok actief is
    public boolean isActief() {
        return actief;
    }

    //Getter
    //Geeft de huidige vertaging in milliseconden terug
    public int getVertraging() {
        return vertraging;
    }

    //Methode versnel
    //Verlaagt de vertraging, maar niet lager dan 100ms
    public void versnel() {
        if(vertraging > 100) {
            vertraging = vertraging - 100;
            timer.setDelay(vertraging);
        }
    }

    //Methode vertraag
    //Verhoogt de vertraging met 100ms
    public void vertraag() {
        vertraging = vertraging + 100;
        timer.setDelay(vertraging);
    }

}
