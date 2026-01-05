package pairmatching.model;

public class InputInformation {

    private final Course course;
    private final Level level;
    private final Mission mission;

    private InputInformation(Course course, Level level, Mission mission) {
        this.course = course;
        this.level = level;
        this.mission = mission;
    }

    public static InputInformation from(String course, String level, String mission) {
        return new InputInformation(Course.valueOf(course), Level.valueOf(level), Mission.valueOf(mission));
    }

    public Course getCourse() {
        return course;
    }

    public Level getLevel() {
        return level;
    }

    public Mission getMission() {
        return mission;
    }

}
