package pod.wmo.steps;

import io.cucumber.java.en.*;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class OpenHomepageStepDefinitions {
    @Given("the user opens {string}")
    public void userCanOpenTheLoginPage(String url) {
        open(url);
    }

    @Then("the logo says {string}")
    public void theLoginPageIsDisplayed(String logoText){
        $(".login_container").shouldHave(text(logoText));
    }

    @Then("the logo is visible")
    public void verifyTheLogoIsVisible(){
        $(".login_logo").shouldBe(visible);
    }

}
