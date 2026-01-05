package pairmatching.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Result {

    private Map<Course, Map<Level, Map<Mission, List<List<String>>>>> result;

    private Result() {
        Map<Mission, List<List<String>>> missionTemp = new HashMap<>();
        for (Mission mission : Mission.values()) {
            missionTemp.put(mission, null);
        }
        Map<Level, Map<Mission, List<List<String>>>> levelTemp = new HashMap<>();
        for (Level level : Level.values()) {
            levelTemp.put(level, missionTemp);
        }
        this.result = new HashMap<>();
        for (Course course : Course.values()) {
            result.put(course, levelTemp);
        }
    }

    public static Result init() {
        return new Result();
    }

    public boolean isExist(InputInformation information) {
        return result.get(information.getCourse())
                .get(information.getLevel())
                .get(information.getMission()) != null;
    }

    public void put(InputInformation information, List<List<String>> pairs) {
        result.get(information.getCourse())
                .get(information.getLevel())
                .put(information.getMission(), pairs);
    }

}
