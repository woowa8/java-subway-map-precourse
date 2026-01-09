package subway.service;

import subway.domain.Station;
import subway.repository.GapRepository;
import subway.repository.StationRepository;

import java.util.List;

public class StationService {
    // 등록
    public void registerStation(Station newStation) {
        // 중복 체크
        if(StationRepository.findByName(newStation.getName()) != null){
            throw new IllegalArgumentException("[ERROR] 이미 등록된 역 이름입니다.");
        }

        StationRepository.addStation(newStation);
    }

    // 삭제
    public void deleteStation(String name) {
        if(StationRepository.findByName(name) == null){    // 사용자가 존재하지 않는 역을 삭제 부탁할 수도 있으므로 이렇게 처리
            throw new IllegalArgumentException("[ERROR] 존재하지 않는 역입니다.");
        }

        if(GapRepository.isStationInAnyLine(name)){
            throw new IllegalArgumentException("[ERROR] 이미 노선에 포함되어 있는 역은 삭제할 수 없습니다.");
        }
        StationRepository.deleteStation(name);
    }

    // 조회
    public List<Station> getAllStations() {
        return StationRepository.stations();
    }
}
