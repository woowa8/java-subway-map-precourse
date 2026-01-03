package subway.controller;

import subway.domain.Line;
import subway.domain.MainMenu;
import subway.domain.Station;
import subway.repository.GapRepository;
import subway.service.LineService;
import subway.view.InputView;
import subway.view.OutputView;

public class LineController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LineService lineService;

    public LineController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lineService = new LineService();
    }

    public void run(){
        outputView.printLine();

        String input = inputView.choose();

        switch (input) {
            case "1" :
                register();
                break;
            case "2" :
                delete();
                break;
            case "3" :
                get();
                break;
            case "B" :
                return;
        }
    }

    private void register() {
        try{
            Line line = inputView.registrationLine();
            String startStations = inputView.registrationStartAndEndLineName("상행");
            String endStations = inputView.registrationStartAndEndLineName("하행");

            lineService.registerLine(line, startStations, endStations);

        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        outputView.printRegisterSuccess(MainMenu.LINE);
    }

    private void delete() {
        try{
            String lineName = inputView.deleteLine();
            lineService.deleteLine(lineName);
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        outputView.printDeleteSuccess(MainMenu.LINE);
    }

    private void get(){
        outputView.printAllLine(lineService.getAllLines());
    }
}
