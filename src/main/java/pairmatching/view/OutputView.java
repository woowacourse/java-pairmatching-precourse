package pairmatching.view;

import java.util.List;
import java.util.StringJoiner;

public class OutputView {

    public void printErrorMsg(String msg) {
        System.out.println("[ERROR] " + msg);
    }

    public void printPairMatching(List<List<String>> pairs) {
        System.out.println();
        if (pairs == null) {
            System.out.println("페어 매칭 결과가 없습니다.");
            return;
        }

        System.out.println("페어 매칭 결과입니다.");
        for (List<String> pair : pairs) {
            StringJoiner stringJoiner = new StringJoiner(" : ");
            for (String name : pair) {
                stringJoiner.add(name);
            }
            System.out.println(stringJoiner);
        }
        System.out.println();
    }

}
