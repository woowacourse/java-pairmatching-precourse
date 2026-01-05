package pairmatching.service;

import pairmatching.model.InputInformation;

public class InputParser {

    private InputParser() {
    }

    public static InputInformation parseCourseAndLevelAndMission(String input) {
        try {
            String[] split = input.split(",");
            return InputInformation.from(split[0], split[1], split[2]);
        } catch (Exception e) {
            throw new IllegalArgumentException("잘못된 입력입니다. 다시 입력해주세요.");
        }
    }

}
