package subway.controller;

import subway.domain.MainMenu;
import subway.view.InputView;
import subway.view.OutputView;

import java.util.Scanner;

public class MainController {
    private final StationController stationController;
    private final LineController lineController;
    private final GapController gapController;

    private final MenuController menuController;

    private final InputView inputView;
    private final OutputView outputView;

    public MainController(Scanner scanner) {
        this.inputView = new InputView(scanner);
        this.outputView = new OutputView();

        this.stationController = new StationController(inputView, outputView);
        this.lineController = new LineController(inputView, outputView);
        this.gapController = new GapController(inputView, outputView);

        this.menuController = new MenuController(
                stationController,
                lineController,
                gapController,
                outputView
        );
    }

    public void run() {
        while (true) {
            outputView.printMain();
            String input = inputView.choose();
            switch (input) {
                case "1" :
                    menuController.execute(MainMenu.STATION);
                    break;
                case "2" :
                    menuController.execute(MainMenu.LINE);
                    break;
                case "3" :
                    menuController.execute(MainMenu.GAP);
                    break;
                case "4" :
                    menuController.execute(MainMenu.PRINT);
                    break;
                case "Q" : {
                    return;    // 끝
                }
            }
        }
    }
}
