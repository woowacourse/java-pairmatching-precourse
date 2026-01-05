package pairmatching.controller;

import static pairmatching.service.FileReaderService.BACKEND_CREW_DIR;
import static pairmatching.service.FileReaderService.FRONTEND_CREW_DIR;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import pairmatching.model.Course;
import pairmatching.model.Crew;
import pairmatching.model.Crews;
import pairmatching.model.InputInformation;
import pairmatching.model.Result;
import pairmatching.service.FileReaderService;
import pairmatching.service.InputParser;
import pairmatching.view.InputView;
import pairmatching.view.OutputView;

public class Controller {

    private final InputView inputView;
    private final OutputView outputView;

    public Controller(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        List<Crew> backendCrews = readCrews(BACKEND_CREW_DIR, Course.BACKEND);
        List<Crew> frontendCrews = readCrews(FRONTEND_CREW_DIR, Course.FRONTEND);
        Crews crews = new Crews(backendCrews, frontendCrews);

        Result result = Result.init();
        String function;
        while (!"Q".equals(function = inputView.readFunctionSelect())) {
            if ("3".equals(function)) {
                result = Result.init();
                outputView.printInitMsg();
                continue;
            }

            if ("1".equals(function)) {
                handlePairMatchingProcess(result, crews);
            }
            if ("2".equals(function)) {
                InputInformation courseAndLevelAndMission = readCourseAndLevelAndMission();
                handlePrintPairMatching(result, courseAndLevelAndMission);
            }
        }
    }

    private List<Crew> readCrews(String dir, Course course) {
        return retryUntilValid(() -> {
            List<String> names = FileReaderService.readFile(dir);
            List<Crew> crews = new ArrayList<>();
            for (String name : names) {
                crews.add(Crew.from(course, name));
            }
            return crews;
        });
    }

    private InputInformation readCourseAndLevelAndMission() {
        return retryUntilValid(() ->
                InputParser.parseCourseAndLevelAndMission(inputView.readCourseAndLevelAndMission())
        );
    }

    private Object handlePairMatchingProcess(Result result, Crews crews) {
        return retryUntilValid(() -> {
            InputInformation courseAndLevelAndMission = readCourseAndLevelAndMission();
            handlePairMatching(result, courseAndLevelAndMission, crews);
            handlePrintPairMatching(result, courseAndLevelAndMission);
            return null;
        });
    }

    private void handlePairMatching(Result result, InputInformation information, Crews crews) {
        // 이미 생성된 정보가 있을 때
        if (result.isExist(information)) {
            String rematching = readRematching();
            if ("아니오".equals(rematching)) {
                throw new IllegalStateException();
            }
        }

        int retry = 0;
        while (retry < 3) {
            try {
                // 정보 생성 및 저장
                List<List<String>> pairs = crews.pairMatching(information.getCourse());
                result.put(information, pairs);
                // 같은 레벨에서 같은 크루가 두 번 이상 만나는지 검사
                result.isAlreadyMatched();
                return;
            } catch (IllegalArgumentException e) {
                retry++;
            }
        }
        throw new IllegalArgumentException("3회 시도까지 매칭이 되지 않았습니다.");
    }

    private String readRematching() {
        return retryUntilValid(() ->
                InputParser.parseYesOrNo(inputView.readRematching())
        );
    }

    private void handlePrintPairMatching(Result result, InputInformation courseAndLevelAndMission) {
        List<List<String>> pairs = result.getPairs(courseAndLevelAndMission);
        outputView.printPairMatching(pairs);
    }

    private <T> T retryUntilValid(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                outputView.printErrorMsg(e.getMessage());
            } catch (IllegalStateException e) {
                continue;
            }
        }
    }

}
