package pairmatching.controller;

import static pairmatching.service.FileReaderService.BACKEND_CREW_DIR;
import static pairmatching.service.FileReaderService.FRONTEND_CREW_DIR;

import java.util.List;
import pairmatching.model.Course;
import pairmatching.model.Crews;
import pairmatching.service.FileReaderService;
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
        Crews backendCrews = readCrews(BACKEND_CREW_DIR, Course.BACKEND);
        Crews frontendCrews = readCrews(FRONTEND_CREW_DIR, Course.FRONTEND);

        String function;
        while (!"Q".equals(function = inputView.readFunctionSelect())) {
            if ("1".equals(function)) {
                pairMatching(backendCrews, frontendCrews);
            }
            if ("2".equals(function)) {
                return;
            }
            if ("3".equals(function)) {
                return;
            }
        }
    }

    private Crews readCrews(String dir, Course course) {
        List<String> names = FileReaderService.readFile(dir);
        return Crews.from(names, course);
    }

    private void pairMatching(Crews backendCrews, Crews frontendCrews) {
        inputView.readPairMatchingInformation();
    }

}
