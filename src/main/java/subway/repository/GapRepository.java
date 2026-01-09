package subway.repository;

import subway.domain.Gap;
import subway.domain.Line;
import subway.domain.Station;

import java.util.*;

public class GapRepository {
    // 한 노선이 여러 구간을 가지고 있기 때문에, 노선을 key로, 구간을 values로 둔다.
    private static final Map<Line, Gap> gaps = new HashMap<>();

    public static Map<Line, Gap> gaps() {
        return Collections.unmodifiableMap(gaps);
    }

    // 노선과 노선 안에 있는 구간들을 연결
    public static void save(Line line, Gap gap) {
        gaps.put(line,gap);
    }

    // 구간 삭제하는 기능
    public static void delete(Line line, Station station) {
        Gap gap = gaps.get(line);
        gap.removeStation(station);
    }

    public static boolean isStationInAnyLine(String stationName) {
        // 여기서 해당하는 station이 어느 gap이라도 속해 있는지를 봐야 한다
        return gaps.values().stream()
                .anyMatch(gap -> gap.getStations().contains(stationName));
    }

    // 조회 하는 기능
    public static Gap findByLine(Line line) {
        return gaps.get(line);
    }
}
