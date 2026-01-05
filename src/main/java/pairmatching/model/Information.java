package pairmatching.model;

public class Information {

    private final Course course;
    private final Level level;
    private final Mission mission;

    private Information(Course course, Level level, Mission mission) {
        this.course = course;
        this.level = level;
        this.mission = mission;
    }

    public static Information from(String course, String level, String mission) {
        return new Information(Course.valueOf(course), Level.valueOf(level), Mission.valueOf(mission));
    }

}
