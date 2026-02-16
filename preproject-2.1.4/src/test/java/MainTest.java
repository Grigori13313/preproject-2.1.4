import koschei.KoscheiTheDeathless;
import koschei.config.AppConfig;
import org.junit.Assert;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainTest {

    @Test
    public void testDeath() {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        KoscheiTheDeathless koschei = context.getBean(KoscheiTheDeathless.class);
        String expected = "На свете есть океан океан, на котором остров , на острове дерево , на дереве заяц , " +
                "в зайце утка , в утке яйцо , в яйце иголка , смерть Кощея на конце иглы";
        Assert.assertEquals(expected, koschei.getDeath());
    }
}
