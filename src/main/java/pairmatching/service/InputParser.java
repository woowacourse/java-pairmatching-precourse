package pairmatching.service;

import pairmatching.model.InputInformation;

public class InputParser {

    private InputParser() {
    }

    public static InputInformation parseCourseAndLevelAndMission(String input) {
        String[] split = input.split(",");
        return InputInformation.from(split[0], split[1], split[2]);
    }

}
