package subway.service;

import subway.domain.Gap;
import subway.domain.Line;
import subway.domain.Station;
import subway.repository.GapRepository;
import subway.repository.LineRepository;
import subway.repository.StationRepository;

import java.util.List;

public class LineService {
    // 등록
    public void registerLine(Line newLine, String startStationName, String endStationName) {
        // 중복 체크
        if(LineRepository.findByName(newLine.getName()) != null){
            throw new IllegalArgumentException("[ERROR] 이미 등록된 노선 이름입니다.");
        }

        Station startStation = StationRepository.findByName(startStationName);
        if (startStation == null) {
            throw new IllegalArgumentException("[ERROR] 존재하지 않는 상행 종점역입니다.");
        }

        Station endStation = StationRepository.findByName(endStationName);
        if (endStation == null) {
            throw new IllegalArgumentException("[ERROR] 존재하지 않는 하행 종점역입니다.");
        }

        LineRepository.addLine(newLine);

        // 새 구간 저장
        // TODO : 노선 만들면서 구간을 새로 저장해야 한다는게 상당히 헷갈리니 주의하자.
        Gap newGap = new Gap(newLine, startStation, endStation);
        GapRepository.save(newLine, newGap);
    }

    // 삭제
    public void deleteLine(String name) {
        if(LineRepository.findByName(name) == null){
            throw new IllegalArgumentException("[ERROR] 존재하지 않는 노선입니다.");
        }

        LineRepository.deleteLineByName(name);
    }

    // 조회
    public List<Line> getAllLines() {
        return LineRepository.lines();
    }
}
