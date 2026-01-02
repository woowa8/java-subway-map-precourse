package subway.controller;

import subway.domain.Line;
import subway.domain.Station;
import subway.domain.SubwayManager;
import subway.repository.GapRepository;
import subway.repository.LineRepository;
import subway.repository.StationRepository;
import subway.view.InputView;
import subway.view.OutputView;

import java.util.List;
import java.util.Scanner;

public class SubwayController {
    private final InputView inputView;
    private final OutputView outputView;
    private final SubwayManager manager;
    private final GapRepository gapRepository;

    public SubwayController(Scanner scanner) {
        this.inputView = new InputView(scanner);
        this.outputView = new OutputView();
        this.gapRepository = new GapRepository();
        manager = new SubwayManager(gapRepository);
    }

    private void init() {
        initStation();
        initLine();
        initGap();
    }

    public void run() {
        init();

        while (true) {
            // 분기 : main일때는 main으로
            if ("메인".equals(manager.getFunction())) {
                outputView.printMain();
                playMain();

                if (manager.isEnd()) {    // 종료
                    break;
                }
                continue;
            }

            if ("역".equals(manager.getFunction())) {
                outputView.printStation();
                playStation();

                continue;
            }

            if ("노선".equals(manager.getFunction())) {
                outputView.printLine();
                playLine();

                continue;
            }

            if ("구간".equals(manager.getFunction())) {
                outputView.printGap();
                playGap();
            }
        }
    }

    private void playMain() {
        String input = inputView.choose();
        if ("1".equals(input)) {  // 메인 > 역으로
            manager.chooseStation();
            return;
        }
        if ("2".equals(input)) {  // 메인 > 노선 으로
            manager.chooseLine();
            return;
        }
        if ("3".equals(input)) {  // 메인 > 구간 으로
            manager.chooseGap();
            return;
        }
        if ("4".equals(input)) {
            outputView.printAllSubway(LineRepository.lines(), gapRepository.getGaps());
            return;
        }
        manager.end();
    }

    private void playStation() {
        String input = inputView.choose();
        if ("1".equals(input)) {
            Station station = inputView.registrationStation();
            manager.registerStation(station);
            // TODO : 차후 OUTPUT VIEW로 이동
            System.out.println("[INFO] 지하철 역이 등록되었습니다.");
            System.out.println();

            manager.back();
            return;
        }

        if ("2".equals(input)) {
            String stationName = inputView.deleteStation();
            boolean isRemoved = manager.deleteStation(stationName);
            // TODO : 차후 OUTPUT VIEW로 이동
            if (isRemoved) {
                System.out.println("[INFO] 지하철 역이 삭제되었습니다.");
                System.out.println();

                manager.back();
                return;
            }
            // TODO : 이거 throw 안해도 되는건지 고민
            System.out.println("[ERROR] 노선에 등록되어 있는 역은 삭제할 수 없습니다.");
            return;
        }

        if ("3".equals(input)) {
            List<Station> stationList = StationRepository.stations();
            outputView.printAllStations(stationList);

            manager.back();
            return;
        }

        manager.back();    // 이 외에는 전부 main으로
    }

    private void playLine() {
        String input = inputView.choose();
        if ("1".equals(input)) {  // 메인 > 역으로
            Line line = inputView.registrationLineName();
            String startName = inputView.registrationStartAndEndLineName("상행");
            String endName = inputView.registrationStartAndEndLineName("하행");

            manager.registerLine(line);
            manager.registerGap(line.getName(), startName, 0);
            manager.registerGap(line.getName(), endName, 1);    // TODO : 하행을 맨 끝으로 고정하는 방법 모름

            // TODO : 차후 OUTPUT VIEW로 이동
            System.out.println("[INFO] 지하철 노선이 등록되었습니다.");
            System.out.println();

            manager.back();
            return;
        }
        if ("2".equals(input)) {    // 노선 삭제
            String lineName = inputView.deleteLine();
            manager.deleteLine(lineName);

            // TODO : 차후 OUTPUT VIEW로 이동
            System.out.println("[INFO] 지하철 노선이 삭제되었습니다.");
            System.out.println();

            manager.back();
            return;
        }
        if ("3".equals(input)) {  // 노선 조회
            List<Line> lineList = LineRepository.lines();
            outputView.printAllLine(lineList);

            manager.back();
            return;
        }

        manager.back();    // 이 외에는 전부 main으로
    }

    private void playGap() {
        String input = inputView.choose();
        if ("1".equals(input)) {  // 구간 등록
            String lineName = inputView.registrationGapInputLine();
            String stationName = inputView.registrationGapInputStations();
            int index = inputView.registrationGapInputInd() - 1;

            manager.registerGap(lineName, stationName, index);

            // TODO : 차후 OUTPUT VIEW로 이동
            System.out.println("[INFO] 구간이 등록되었습니다.");
            System.out.println();

            manager.back();
            return;
        }
        if ("2".equals(input)) {    // 구간 삭제
            String lineName = inputView.deleteGapLine();
            String stationName = inputView.deleteGapStations();
            manager.deleteGap(lineName, stationName);

            // TODO : 차후 OUTPUT VIEW로 이동
            System.out.println("[INFO] 구간이 삭제되었습니다.");
            System.out.println();

            manager.back();
            return;
        }

        manager.back();    // 이 외에는 전부 main으로
    }

    private void initStation() {
        manager.registerStation(new Station("교대역"));
        manager.registerStation(new Station("강남역"));
        manager.registerStation(new Station("역삼역"));
        manager.registerStation(new Station("남부터미널역"));
        manager.registerStation(new Station("양재역"));
        manager.registerStation(new Station("양재시민의숲역"));
        manager.registerStation(new Station("매봉역"));
    }

    private void initLine() {
        manager.registerLine(new Line("2호선"));
        manager.registerLine(new Line("3호선"));
        manager.registerLine(new Line("신분당선"));
    }

    private void initGap() {
        manager.registerGap("2호선", "교대역", 0);
        manager.registerGap("2호선", "강남역", 1);
        manager.registerGap("2호선", "역삼역", 2);

        manager.registerGap("3호선", "교대역", 0);
        manager.registerGap("3호선", "남부터미널역", 1);
        manager.registerGap("3호선", "양재역", 2);
        manager.registerGap("3호선", "매봉역", 3);

        manager.registerGap("신분당선", "강남역", 0);
        manager.registerGap("신분당선", "양재역", 1);
        manager.registerGap("신분당선", "양재시민의숲역", 2);
    }
}
