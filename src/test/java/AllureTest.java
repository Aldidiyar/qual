import io.qameta.allure.*;
import org.testng.annotations.Test;

import java.io.ByteArrayInputStream;

public class AllureTest {

    @Test
    @Description("Description")
    @Severity(SeverityLevel.NORMAL)
    @Link(name="link", url="google.com")
    @Owner("Owner")
    @Epic("epic")
    @Feature("feature")
    @Story("story")
    public void testAllure() {
        AllureSteps allureSteps = new AllureSteps();
        allureSteps.step1();
        allureSteps.step2("Variable");
        Allure.attachment("screenshot", new ByteArrayInputStream("Screenshot".getBytes()));
    }
}
