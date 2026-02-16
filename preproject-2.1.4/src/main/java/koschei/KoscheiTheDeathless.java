package koschei;


import koschei.models.Ocean1;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class KoscheiTheDeathless {

    private Ocean1 ocean1;


    @Autowired
    public void setOcean1(Ocean1 ocean1) {
        this.ocean1 = ocean1;
    }

    public String getDeath() {

        return "На свете есть океан " + ocean1;

    }


}
