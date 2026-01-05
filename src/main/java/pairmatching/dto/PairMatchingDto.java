package pairmatching.dto;

import java.util.Objects;
import pairmatching.model.Course;

public class PairMatchingDto {

    private final String course;
    private final String level;
    private final String mission;

    private PairMatchingDto(String course, String level, String mission) {
        this.course = course;
        this.level = level;
        this.mission = mission;
    }

    public static PairMatchingDto of(String course, String level, String mission) {
        return new PairMatchingDto(course, level, mission);
    }

    public boolean isBackend() {
        return Course.BACKEND.name().equals(course);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PairMatchingDto that = (PairMatchingDto) o;
        return Objects.equals(course, that.course) && Objects.equals(level, that.level)
                && Objects.equals(mission, that.mission);
    }

    @Override
    public int hashCode() {
        return Objects.hash(course, level, mission);
    }

}
