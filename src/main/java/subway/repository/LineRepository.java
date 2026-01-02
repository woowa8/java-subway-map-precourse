package subway.repository;

import subway.domain.Line;
import subway.domain.Station;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class LineRepository {
    private static final List<Line> lines = new ArrayList<>();

    public static List<Line> lines() {
        return Collections.unmodifiableList(lines);
    }

    public static boolean contains(Line line) {
        return lines.contains(line);
    }

    public static Line findByName(String lineName) {
        for (Line line : lines) {
            if(lineName.equals(line.getName())){
                return line;
            }
        }
        return null;
    }

    public static List<Line> findAll() {
        return lines;
    }

    public static void addLine(Line line) {
        lines.add(line);
    }

    public static boolean deleteLineByName(String name) {
        return lines.removeIf(line -> Objects.equals(line.getName(), name));
    }
}
