package pairmatching.service;

import pairmatching.dto.PairMatchingDto;

public class InputParser {

    private InputParser() {
    }

    public static PairMatchingDto parsePairMatchingInformation(String input) {
        String[] split = input.split(",");
        return PairMatchingDto.of(split[0], split[1], split[2]);
    }

}
