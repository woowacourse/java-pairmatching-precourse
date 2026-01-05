package pairmatching.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import pairmatching.dto.PairMatchingResultDto;

public class Crews {

    private final List<Crew> crews;

    private Crews(List<Crew> crews) {
        this.crews = crews;
    }

    public static Crews from(List<String> names, Course course) {
        List<Crew> crews = new ArrayList<>();
        for (String name : names) {
            crews.add(Crew.from(course, name));
        }
        return new Crews(crews);
    }

    public PairMatchingResultDto pairMatching() {
        List<String> crewNames = new ArrayList<>();
        for (Crew crew : crews) {
            crewNames.add(crew.getName());
        }

        List<String> shuffledCrew = Randoms.shuffle(crewNames);
        return makePair(shuffledCrew);
    }

    private PairMatchingResultDto makePair(List<String> crewNames) {
        List<List<String>> pairs = new ArrayList<>();
        for (int i = 0; i < crewNames.size(); i += 2) {
            List<String> pair = new ArrayList<>();
            pair.add(crewNames.get(i));
            pair.add(crewNames.get(i + 1));
            pairs.add(pair);
        }

        // 홀수면 마지막 pair는 3명이 한 팀
        if (crewNames.size() % 2 != 0) {
            pairs.get(pairs.size() - 1).add(crewNames.get(crewNames.size() - 1));
        }

        return PairMatchingResultDto.of(pairs);
    }

}
