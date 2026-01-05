package pairmatching.service;

import pairmatching.model.Information;

public class InputParser {

    private InputParser() {
    }

    public static Information parseCourseAndLevelAndMission(String input) {
        String[] split = input.split(",");
        return Information.from(split[0], split[1], split[2]);
    }

}
