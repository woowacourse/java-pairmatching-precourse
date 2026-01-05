package pairmatching.model;

import java.util.List;

public class Crews {

    private final List<Crew> backends;
    private final List<Crew> frontends;

    public Crews(List<Crew> backends, List<Crew> frontends) {
        this.backends = backends;
        this.frontends = frontends;
    }

}
