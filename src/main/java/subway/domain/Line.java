package subway.domain;

public class Line {
    private String name;

    public Line(String name) {
        validateName(name);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    private void validateName(String name) {
        if (name.length() < 2) {
            throw new IllegalArgumentException("[ERROR] 역 이름은 두 글자 이상이어야 합니다.");
        }
    }
}
