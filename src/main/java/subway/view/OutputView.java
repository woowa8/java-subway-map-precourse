package subway.view;

import subway.domain.Gap;
import subway.domain.Line;
import subway.domain.MainMenu;
import subway.domain.Station;

import java.util.List;
import java.util.Map;

public class OutputView {

    public void printRegisterSuccess(MainMenu menu){
        System.out.println("[INFO] " + menu.getDisplayName() + "이 등록되었습니다.");
        System.out.println();
    }

    public void printDeleteSuccess(MainMenu menu){
        System.out.println("[INFO] " + menu.getDisplayName() + "이 삭제되었습니다.");
        System.out.println();
    }

    public void printMain() {
        System.out.println("## 메인 화면");
        System.out.println("1. 역 관리");
        System.out.println("2. 노선 관리");
        System.out.println("3. 구간 관리");
        System.out.println("4. 지하철 노선도 출력");
        System.out.println("Q. 종료");
        System.out.println();
    }

    public void printStation() {
        System.out.println("## 역 관리 화면");
        System.out.println("1. 역 등록");
        System.out.println("2. 역 삭제");
        System.out.println("3. 역 조회");
        System.out.println("B. 돌아가기");
        System.out.println();
    }

    public void printLine() {
        System.out.println("## 노선 관리 화면");
        System.out.println("1. 노선 등록");
        System.out.println("2. 노선 삭제");
        System.out.println("3. 노선 조회");
        System.out.println("B. 돌아가기");
        System.out.println();
    }

    public void printGap() {
        System.out.println("## 구간 관리 화면");
        System.out.println("1. 구간 등록");
        System.out.println("2. 구간 삭제");
        System.out.println("B. 돌아가기");
        System.out.println();
    }

    public void printAllSubway(List<Line> lines, Map<Line, Gap> gaps) {
        System.out.println("## 지하철 노선도");
        for(Line line : lines) {
            System.out.println("[INFO] " + line.getName());
            System.out.println("[INFO] ---");

            Gap gap = gaps.get(line);
            List<Station> stations = gap.getStations();

            printAllStations(stations);
        }
    }

    public void printAllLine(List<Line> lineList) {
        for (Line line : lineList) {
            System.out.println("[INFO] " + line.getName());
        }
        System.out.println();
    }

    public void printAllStations(List<Station> stationList) {
        for (Station station : stationList) {
            System.out.println("[INFO] " + station.getName());
        }
        System.out.println();
    }
}
