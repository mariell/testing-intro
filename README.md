# Welcome to the Testing Intro Project!

## Setting up your IDE
In IntelliJ, go into Settings > Plugins and download the following:
- Gherkin
- Cucumber for Java

## Writing Automation Scripts
### Feature Files
For each set of test cases, create one .feature file in src/test/java/pod/wmo/features and name it accordingly. 
Write each of your test cases in a Given - When - Then format.
```
Feature: Name of feature
    Scenario: Scenario 1
        Given: Given step
        And: secondary Given step
        When: When step
        And: secondary When step
        Then: Then step
        And: secondary Then step
    Scenario: Scenario 2
        Given:
        When:
        Then:
```
### Steps
For each .feature file, go into src/test/java/pod/wmo/features and create one .java file. You need to define one method for each step, following the following format:
```declarative
@Given("Text in .feature file. Use {type} to use variables.")
public void givenMethodName(){
    //do things in Selenide here.
}

@When("Text in .feature file. Use {type} to use variables.")
public void whenMethodName(){
    //do things in Selenide here
}

@Then("Text in .feature file. Use {type} to use variables.")
public void thenMethodName(){
    //do things in Selenide here
}
```

Given, When, and Then steps should be annotated with @Given, @When, and @Then respectively.

## Running the tests
You can run the feature files by hitting the play button next to the `Feature:` line on each feature file! Each scenario will also have its own play button, which you can use to run specific scenarios only.
