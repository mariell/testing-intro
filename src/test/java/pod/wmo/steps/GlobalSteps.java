package pod.wmo.steps;

import io.cucumber.java.en.Given;

import static com.codeborne.selenide.Selenide.open;

public class GlobalSteps {
    @Given("the user opens {string}")
    public void userCanOpenPage(String url) {
        open(url);
    }
}
