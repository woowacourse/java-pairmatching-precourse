package pairmatching.model;

import java.util.ArrayList;
import java.util.List;

public enum Mission {

    RACING_CAR("자동차경주", Level.LEVEL1),
    LOTTO("로또", Level.LEVEL1),
    NUMBER_BASEBALL("숫자야구게임", Level.LEVEL1),

    SHOPPING_CART("장바구니", Level.LEVEL2),
    PAYMENT("결제", Level.LEVEL2),
    SUBWAY("지하철노선도", Level.LEVEL2),

    IMPROVEMENT("성능개선", Level.LEVEL4),
    DEPLOY("배포", Level.LEVEL4);

    private final String name;
    private final Level level;

    Mission(String name, Level level) {
        this.name = name;
        this.level = level;
    }

    public static List<Mission> values(Level level) {
        List<Mission> missions = new ArrayList<>();
        for (Mission mission : Mission.values()) {
            if (mission.level == level) {
                missions.add(mission);
            }
        }
        return missions;
    }

    public static Mission from(String name) {
        for (Mission mission : Mission.values()) {
            if (mission.name.equals(name)) {
                return mission;
            }
        }
        throw new IllegalArgumentException("없는 미션입니다.");
    }

    public static String level1() {
        return RACING_CAR.name + " | " + LOTTO.name + " | " + NUMBER_BASEBALL.name;
    }

    public static String level2() {
        return SHOPPING_CART.name + " | " + PAYMENT.name + " | " + SUBWAY.name;
    }

    public static String level3() {
        return "";
    }

    public static String level4() {
        return IMPROVEMENT.name + " | " + DEPLOY.name;
    }

    public static String level5() {
        return "";
    }

}
