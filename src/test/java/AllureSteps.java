import io.qameta.allure.Step;

public class AllureSteps {

    @Step("Step 1")
    public void step1() {
        System.out.println("step1");
    }

    @Step("Step 2 {variable}")
    public void step2(String variable) {
        System.out.println("step2");
    }
}
