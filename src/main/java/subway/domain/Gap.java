package subway.domain;

import java.util.*;

public class Gap {
    // 구간의 경우는 두 가지를 연결하므로, 두 가지 필드 요소를 가진다.
    private final Line line;
    private final List<Station> stations;

    public Gap(Line line, Station start, Station end) {
        this.line = line;
        this.stations = new ArrayList<>();
        stations.add(0, start);    // 상행 추가
        stations.add(stations.size()-1, end);    // 하행 추가
    }

    // 노선에 저장하기 위한 add 필요
    public void addStation(Station station, int order){
        stations.add(order, station);
    }

    // 각각을 조회하는 getter
    public List<Station> getStations() {
        return stations;
    }

    public Line getLine() {
        return line;
    }

    // 삭제 로직 역시 검증을 여기로 옮긴다.
    public void removeStation(Station station){
        if (stations.size() <= 2) {
            throw new IllegalArgumentException("[ERROR] 구간이 2개 이하일 때는 삭제할 수 없습니다.");
        }
        if(!stations.contains(station)){
            throw new IllegalArgumentException("[ERROR] 해당 역이 노선에 존재하지 않습니다.");
        }
        stations.remove(station);
    }
}
