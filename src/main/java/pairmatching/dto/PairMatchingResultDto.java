package pairmatching.dto;

import java.util.List;

public class PairMatchingResultDto {

    private final List<List<String>> pairMatchingResult;

    private PairMatchingResultDto(List<List<String>> pairMatchingResult) {
        this.pairMatchingResult = pairMatchingResult;
    }

    public static PairMatchingResultDto of(List<List<String>> pairMatchingResult) {
        return new PairMatchingResultDto(pairMatchingResult);
    }

}
