package pairmatching.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Crews {

    private final Map<Course, List<Crew>> crews;

    public Crews(List<Crew> backends, List<Crew> frontends) {
        this.crews = new HashMap<>();
        crews.put(Course.BACKEND, backends);
        crews.put(Course.FRONTEND, frontends);
    }

    public List<List<String>> pairMatching(Course course) {
        List<String> crewNames = new ArrayList<>();
        for (Crew crew : crews.get(course)) {
            crewNames.add(crew.getName());
        }

        return makePair(Randoms.shuffle(crewNames));
    }

    private List<List<String>> makePair(List<String> crewNames) {
        List<List<String>> pairs = new ArrayList<>();
        for (int i = 0; i < crewNames.size(); i += 2) {
            List<String> pair = new ArrayList<>();
            pair.add(crewNames.get(i));
            pair.add(crewNames.get(i + 1));
            pairs.add(pair);
        }

        if (crewNames.size() % 2 != 0) {
            pairs.get(pairs.size() - 1).add(crewNames.get(crewNames.size() - 1));
        }

        return pairs;
    }

}
