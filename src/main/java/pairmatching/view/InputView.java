package pairmatching.view;

import camp.nextstep.edu.missionutils.Console;
import pairmatching.model.Course;
import pairmatching.model.Mission;

public class InputView {

    public String readFunctionSelect() {
        System.out.println("기능을 선택하세요.");
        System.out.println("1. 페어 매칭");
        System.out.println("2. 페어 조회");
        System.out.println("3. 페어 초기화");
        System.out.println("Q. 종료");
        return Console.readLine();
    }

    public String readCourseAndLevelAndMission() {
        System.out.println();
        printWooWaInformation();
        System.out.println("과정, 레벨, 미션을 선택하세요.");
        System.out.println("ex) 백엔드, 레벨1, 자동차경주");
        return Console.readLine();
    }

    public String readRematching() {
        System.out.println();
        System.out.println("매칭 정보가 있습니다. 다시 매칭하시겠습니까?");
        System.out.println("네 | 아니오");
        return Console.readLine();
    }

    private void printWooWaInformation() {
        System.out.println("#############################################");
        System.out.println("과정: " + Course.BACKEND.getName() + " | " + Course.FRONTEND.getName());
        System.out.println("미션: ");
        System.out.println(" - 레벨1: " + Mission.level1());
        System.out.println(" - 레벨2: " + Mission.level2());
        System.out.println(" - 레벨3: " + Mission.level3());
        System.out.println(" - 레벨4: " + Mission.level4());
        System.out.println(" - 레벨5: " + Mission.level5());
        System.out.println("#############################################");
    }

}
