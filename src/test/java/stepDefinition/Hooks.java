package stepDefinition;

import config.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import utility.CommonUtility;

import java.io.IOException;


public class Hooks {

    @Before
    public void launchBrowser() throws InterruptedException, IOException {
       BaseClass.setDriver();


    }
@After(order = 0)
public void captureScreenSotOnFailure(Scenario scenario) throws IOException {
    if (scenario.isFailed())
        CommonUtility.screenShot();


}

    @After(order = 1)
   public void tearDown() {
      BaseClass.closeBrowser();
    }

}
