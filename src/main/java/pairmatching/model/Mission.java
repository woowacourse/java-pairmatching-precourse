package pairmatching.model;

public enum Mission {

    RACING_CAR("자동차경주"),
    LOTTO("로또"),
    NUMBER_BASEBALL("숫자야구게임"),

    SHOPPING_CART("장바구니"),
    PAYMENT("결제"),
    SUBWAY("지하철노선도"),

    IMPROVEMENT("성능개선"),
    DEPLOY("배포");

    private final String name;

    Mission(String name) {
        this.name = name;
    }

    public static String level1() {
        return RACING_CAR.name + " | " + LOTTO.name + " | " + NUMBER_BASEBALL;
    }

    public static String level2() {
        return SHOPPING_CART.name + " | " + PAYMENT.name + " | " + SUBWAY;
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
