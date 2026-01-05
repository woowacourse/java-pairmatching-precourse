package pairmatching.model;

import java.util.ArrayList;
import java.util.List;

public class Crews {

    private final List<Crew> crews;

    private Crews(List<Crew> crews) {
        this.crews = crews;
    }

    public static Crews from(List<String> names, Course course) {
        List<Crew> crews = new ArrayList<>();
        for (String name : names) {
            crews.add(Crew.from(course, name));
        }
        return new Crews(crews);
    }


}
