package hooks;

import base.DriverFactory;
import io.cucumber.java.*;

public class Hooks {

    @Before
    public void setup() {
        DriverFactory.initDriver();
    }

    @After
    public void teardown() {
        DriverFactory.quitDriver();
    }
}

