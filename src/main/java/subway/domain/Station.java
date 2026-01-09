package subway.domain;

import subway.repository.StationRepository;

public class Station {
    private String name;

    public Station(String name) {
        validateName(name);
        validateDuplicate(name);

        this.name = name;
    }

    public String getName() {
        return name;
    }

    // 추가 기능 구현

    private void validateName(String name) {
        if (name.length() < 2) {
            throw new IllegalArgumentException("[ERROR] 역 이름은 두 글자 이상이어야 합니다.");
        }

        if (!name.matches("[ㄱ-ㅎ|ㅏ-ㅣ|가-힣]+")) {
            throw new IllegalArgumentException("[ERROR] 역 이름은 한글이어야 합니다.");
        }
    }

    private void validateDuplicate(String name) {
        Station target = StationRepository.findByName(name);
        if (StationRepository.contains(target)) {
            throw new IllegalArgumentException("[ERROR] 이미 있는 지하철 역입니다.");
        }
    }
}
