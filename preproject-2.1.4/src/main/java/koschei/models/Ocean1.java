package koschei.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class Ocean1 {


    @Autowired
    private Island2 island2;

    public Island2 getIsland2() {
        return island2;
    }

    @Override
    public String toString() {
        return "океан, на котором остров " + island2;
    }
}
