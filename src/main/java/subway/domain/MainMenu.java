package subway.domain;

/*
이동 상태를 표현하기 위한 추가 ENUM 메뉴
 */
public enum MainMenu {
    STATION("지하철 역"),
    LINE("지하철 노선"),
    GAP("구간"),
    PRINT("출력");

    private final String displayName;

    MainMenu(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
