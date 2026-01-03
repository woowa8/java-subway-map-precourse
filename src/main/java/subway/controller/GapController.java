package subway.controller;

import subway.domain.MainMenu;
import subway.service.GapService;
import subway.view.InputView;
import subway.view.OutputView;

public class GapController {
    private final InputView inputView;
    private final OutputView outputView;
    private final GapService gapService;

    public GapController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
        gapService = new GapService();
    }

    public void run(){
        outputView.printGap();
        System.out.println();

        String input = inputView.choose();
        switch (input) {
            case "1" :
                register();
                break;
            case "2" :
                delete();
                break;
            case "B" :
                return; // 자신을 불러온 메서드로 돌아간다.
        }
    }

    private void register() {
        try{
            String lineName = inputView.registrationGapInputLine();
            String stationName = inputView.registrationGapInputStations();
            int order = inputView.registrationGapInputInd();

            gapService.registerGap(lineName, stationName, order);
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        outputView.printRegisterSuccess(MainMenu.GAP);
    }

    private void delete() {
        try{
            String stationName = inputView.deleteGapStations();
            String lineName = inputView.deleteGapLine();

            gapService.deleteGap(lineName, stationName);
        } catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        outputView.printDeleteSuccess(MainMenu.STATION);
    }
}
