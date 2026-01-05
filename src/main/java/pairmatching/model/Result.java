package pairmatching.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Result {

    private Map<Course, Map<Level, Map<Mission, List<List<String>>>>> result;

    private Result() {
        this.result = new HashMap<>();
    }

    public static Result init() {
        return new Result();
    }

    public void reset() {
        result = new HashMap<>();
    }

    public boolean isExist(InputInformation information) {
        return result.get(information.getCourse())
                .get(information.getLevel())
                .get(information.getMission()) != null;
    }

}
