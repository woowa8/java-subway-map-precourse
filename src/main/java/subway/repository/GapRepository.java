package subway.repository;

import subway.domain.Line;
import subway.domain.Station;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GapRepository {
    private final Map<Line, List<Station>> gaps;

    public GapRepository() {
        this.gaps = new HashMap<>();
    }

    public Map<Line, List<Station>> getGaps() {
        return gaps;
    }

    // 구간 등록하는 기능
    public void add(Station newStation, Line line, int ind) {
        List<Station> stations = gaps.getOrDefault(line, new ArrayList<Station>());
        stations.add(ind, newStation);
        gaps.put(line,stations);
    }

    // 구간 삭제하는 기능
    public boolean delete(Station newStation, Line line) {
        List<Station> stations = gaps.getOrDefault(line, new ArrayList<Station>());
        if (stations.size() <= 2) {
            return false;
        }
        return stations.remove(newStation);
    }

    public Station findByStationName(Line target, String stationName) {
        List<Station> stations = gaps.get(target);

        for (Station station : stations) {
            if (station.getName().equals(stationName)) {
                return station;
            }
        }
        return null;
    }
}
