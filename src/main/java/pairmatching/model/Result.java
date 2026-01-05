package pairmatching.model;

import java.util.HashMap;
import java.util.Map;

public class Result {

    private Map<Course, Map<Level, Mission>> result;

    private Result() {
        this.result = new HashMap<>();
    }

    public static Result init() {
        return new Result();
    }

    public void reset() {
        result = new HashMap<>();
    }

}
