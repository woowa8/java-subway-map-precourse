package subway.service;

import subway.domain.Gap;
import subway.domain.Line;
import subway.domain.Station;
import subway.repository.GapRepository;
import subway.repository.LineRepository;
import subway.repository.StationRepository;

public class GapService {
    // 등록
    public void registerGap(String lineName, String stationName, int order) {
        Line line = LineRepository.findByName(lineName);
        Station station = StationRepository.findByName(stationName);

        if (line == null) {
            throw new IllegalArgumentException("[ERROR] 존재하지 않는 노선입니다.");
        }

        if (station == null) {
            throw new IllegalArgumentException("[ERROR] 존재하지 않는 역입니다.");
        }

        Gap targetGap = GapRepository.findByLine(line);

        if (order < 1 || order >= targetGap.getStations().size()) {   // size() - 1이 아니라 size()로 해야 추가했을 때 맨 뒤로 간다.
            throw new IllegalArgumentException("[ERROR] 종점 위치에는 역을 추가할 수 없습니다.");
        }

        targetGap.addStation(station, order);    // line이 뭔지 알고 있으므로 안 들어간다. gap을 찾기 위해 line을 사용한 것이다.
    }

    // 삭제
    public void deleteGap(String lineName, String stationName) {
        Line line = LineRepository.findByName(lineName);

        if (line == null) {
            throw new IllegalArgumentException("[ERROR] 존재하지 않는 노선입니다.");
        }

        Gap targetGap = GapRepository.findByLine(line);
        Station station = targetGap.getStations().stream()
                .filter(s -> s.getName().equals(stationName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("[ERROR] 노선 안에 해당하는 역이 없습니다."));

        GapRepository.delete(line, station);
    }
}
