import Controller.GameClock;
import Controller.GameController;
import Controller.InvoerController;
import Model.GameBord;
import View.BedieningsPaneel;
import View.GameBordPaneel;
import View.Hoofdscherm;
import View.StatistiekPaneel;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            GameBord bord = new GameBord(1000, 1000);
            GameClock klok = new GameClock();
            GameController controller = new GameController(bord, klok);
            InvoerController invoerController = new InvoerController(controller);

            GameBordPaneel gameBordPaneel = new GameBordPaneel(bord, invoerController);
            BedieningsPaneel bedieningsPaneel = new BedieningsPaneel(controller, invoerController);
            StatistiekPaneel statistiekPaneel = new StatistiekPaneel();

            Hoofdscherm hoofdscherm = new Hoofdscherm(
                    gameBordPaneel,
                    bedieningsPaneel,
                    statistiekPaneel,
                    bord,
                    klok);

            controller.setHoofdscherm(hoofdscherm);

            hoofdscherm.toonScherm();
        });

    }

}
