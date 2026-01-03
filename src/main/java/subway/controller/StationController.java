package subway.controller;

import subway.domain.MainMenu;
import subway.domain.Station;
import subway.service.StationService;
import subway.view.InputView;
import subway.view.OutputView;

public class StationController {
    private final InputView inputView;
    private final OutputView outputView;
    private final StationService stationService;

    public StationController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.stationService = new StationService();
    }

    public void run() {
        outputView.printStation();

        String input = inputView.choose();
        switch (input) {
            case "1":
                register();
                break;
            case "2":
                delete();
                break;
            case "3":
                get();
                break;
            case "B":
                return;
        }
    }

    private void register() {
        try {
            Station station = inputView.registrationStation();
            stationService.registerStation(station);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        outputView.printRegisterSuccess(MainMenu.STATION);
    }

    private void delete() {
        try {
            String stationName = inputView.deleteStation();
            stationService.deleteStation(stationName);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        outputView.printDeleteSuccess(MainMenu.STATION);
    }

    private void get() {
        outputView.printAllStations(stationService.getAllStations());
    }
}
