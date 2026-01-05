package pairmatching.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Result {

    private Map<Course, Map<Level, Map<Mission, List<List<String>>>>> result;

    private Result() {
        Map<Level, Map<Mission, List<List<String>>>> temp = new HashMap<>();
        for (Level level : Level.values()) {
            temp.put(level, new HashMap<>());
            for (Mission mission : Mission.values(level)) {
                temp.get(level).put(mission, null);
            }
        }
        this.result = new HashMap<>();
        for (Course course : Course.values()) {
            result.put(course, temp);
        }
    }

    public static Result init() {
        return new Result();
    }

    public List<List<String>> getPairs(InputInformation information) {
        return result.get(information.getCourse())
                .get(information.getLevel())
                .get(information.getMission());
    }

    public boolean isExist(InputInformation information) {
        return getPairs(information) != null;
    }

    public void put(InputInformation information, List<List<String>> pairs) {
        result.get(information.getCourse())
                .get(information.getLevel())
                .put(information.getMission(), pairs);
    }

    public void isAlreadyMatched() {
        for (Course course : Course.values()) {
            for (Level level : Level.values()) {
                validateAlreadyMatched(result.get(course).get(level), level);
            }
        }
    }

    private void validateAlreadyMatched(Map<Mission, List<List<String>>> sameLevelPairs, Level level) {
        if (sameLevelPairs.isEmpty()) {
            return;
        }

        for (Mission x : Mission.values(level)) {
            for (Mission y : Mission.values(level)) {
                checkSameLevel(sameLevelPairs, x, y);
            }
        }
    }

    private void checkSameLevel(Map<Mission, List<List<String>>> sameLevelPairs, Mission x, Mission y) {
        if (x == y) {
            return;
        }

        List<List<String>> pairsX = sameLevelPairs.get(x);
        List<List<String>> pairsY = sameLevelPairs.get(y);
        if (pairsX == null || pairsY == null) {
            return;
        }

        for (int i = 0; i < pairsX.size(); i++) {
            for (int j = i + 1; j < pairsY.size(); j++) {
                check(pairsX.get(i), pairsY.get(j));
            }
        }
    }

    private void check(List<String> pairX, List<String> pairY) {
        if (pairX.size() != pairY.size()) {
            return;
        }

        pairX.sort(String::compareTo);
        pairY.sort(String::compareTo);

        for (int i = 0; i < pairX.size(); i++) {
            if (!pairX.get(i).equals(pairY.get(i))) {
                return;
            }
        }
        throw new IllegalArgumentException("중복되는 페어가 있으므로 다시 섞습니다.");
    }

}
