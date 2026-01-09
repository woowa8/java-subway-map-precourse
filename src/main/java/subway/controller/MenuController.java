package subway.controller;

import subway.domain.Gap;
import subway.domain.Line;
import subway.domain.MainMenu;
import subway.repository.GapRepository;
import subway.repository.LineRepository;
import subway.view.OutputView;

import java.util.List;
import java.util.Map;

/*
역, 노선, 구간을 모두 하나로 묶는 컨트롤러
 */
public class MenuController {
    private final StationController stationController;
    private final LineController lineController;
    private final GapController gapController;
    private final OutputView outputView;

    public MenuController(
            StationController stationController,
            LineController lineController,
            GapController gapController,
            OutputView outputView
    ){
        this.stationController = stationController;
        this.lineController = lineController;
        this.gapController = gapController;
        this.outputView = outputView;
    }

    public void execute(MainMenu menu){
        switch(menu){
            case STATION :
                stationController.run();
                return;
            case LINE :
                lineController.run();
                return;
            case GAP :
                gapController.run();
                return;
            case PRINT :
                handlePrintSubwayMap();
                return;
        }
    }

    private void handlePrintSubwayMap() {
        try {    // 가독성을 위해 print method으 try catch를 외부 메서드로 분리
            printSubwayMap();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // TODO : Controller가 Repository를 직접 호출하지 않도록 Service 만들어서 이동 필요
    private void printSubwayMap() {
        List<Line> lines = LineRepository.lines();

        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 노선 정보가 없습니다.");
        }

        Map<Line, Gap> gaps = GapRepository.gaps();

        if (gaps == null || gaps.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 역과 연결된 노선 정보가 없습니다.");
        }

        outputView.printAllSubway(lines, gaps);
    }
}
