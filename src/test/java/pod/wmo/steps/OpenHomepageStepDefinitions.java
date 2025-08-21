package pod.wmo.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class OpenHomepageStepDefinitions {
    @Given("the user opens {string}")
    public void userCanOpenTheLoginPage(String url) {
        open(url);
    }

    @Then("the login page is displayed")
    public void theLoginPageIsDisplayed(){
        $(".login_container").shouldBe(visible);
    }

    @Then("the logo is visible")
    public void verifyTheLogoIsVisible(){
        $(".login_logo").shouldBe(visible);
    }


}
