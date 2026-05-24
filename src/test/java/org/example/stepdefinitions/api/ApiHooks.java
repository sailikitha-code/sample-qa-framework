package org.example.stepdefinitions.api;

import io.cucumber.java.Before;
import org.example.api.base.ApiBase;

public class ApiHooks {

    @Before("@api")
    public void beforeApiScenario() {

        ApiBase.reset();
    }
}