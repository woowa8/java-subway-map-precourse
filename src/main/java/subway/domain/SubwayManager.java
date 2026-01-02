package subway.domain;

import subway.repository.GapRepository;
import subway.repository.LineRepository;
import subway.repository.StationRepository;

import java.util.List;

public class SubwayManager {
    // 필요한 필드 : 종료 여부, 진행중인 기능
    private boolean isEnd;
    private String function;
    private final GapRepository gapRepository;

    public SubwayManager(GapRepository gapRepository) {
        this.isEnd = false;
        this.function = "메인";
        this.gapRepository = gapRepository;
    }

    // 돌아가기 기능
    public void back() {
        function = "메인";
    }

    public String getFunction() {
        return function;
    }

    public void chooseStation() {
        function = "역";
    }

    public void chooseLine() {
        function = "노선";
    }

    public void chooseGap() {
        function = "구간";
    }

    public boolean isEnd(){
        return isEnd;
    }

    // 종료 기능
    public void end() {
        this.isEnd = true;
    }

    // 역 등록 기능
    public void registerStation(Station station) {
        StationRepository.addStation(station);
    }

    // 역 삭제 기능
    public boolean deleteStation(String name) {
        // 모든 line 구하기
        List<Line> lines = LineRepository.findAll();
        for (Line line : lines) {
            Station station = gapRepository.findByStationName(line, name);
            if (station != null) {    // 이미 노선에 포함이라 삭제 불가능
                return false;
            }
        }
        return StationRepository.deleteStation(name);
    }

    // 노선 등록 기능
    public void registerLine(Line line) {
        LineRepository.addLine(line);
    }

    // 노선 삭제 기능
    public boolean deleteLine(String lineName) {
        // TODO : 구간 삭제 안해도 되는지 모르겠음....
        return LineRepository.deleteLineByName(lineName);
    }

    // 구간 등록 기능 : 구간 repository가 있어야 한다.
    public void registerGap(String lineName, String stationName, int ind) {
        Line target = LineRepository.findByName(lineName);
        Station station = StationRepository.findByName(stationName);

        gapRepository.add(station, target, ind);
    }

    // 구간 삭제 기능
    public boolean deleteGap(String lineName, String stationName) {
        Line target = LineRepository.findByName(lineName);
        Station station = gapRepository.findByStationName(target, stationName);

        return gapRepository.delete(station, target);
    }
}
