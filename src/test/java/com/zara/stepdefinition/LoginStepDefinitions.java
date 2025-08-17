package com.zara.stepdefinition;

import com.zara.steps.LoginSteps;
import io.cucumber.java.en.Given;

public class LoginStepDefinitions {
    private final LoginSteps login = new LoginSteps();

    @Given("User open Zara home page is open and login is performed if provided")
    public void openAndLoginIfProvided() {
        login.openAndLoginIfProvided();
    }
}
