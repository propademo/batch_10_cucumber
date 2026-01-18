package config;

//import com.sun.tools.javac.util.Assert;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;

public class BaseClass {
public static WebDriver driver;
static Properties prop;
  public static WebDriver getDriver(){
    return driver;
  }

    public static void setDriver() throws InterruptedException, IOException {
      loadEnv();

        if (prop.getProperty("browser").equals("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            String sessionId = ((RemoteWebDriver) driver).getSessionId().toString();
            System.out.println("Session ID: " + sessionId);
        }

else if (prop.getProperty("browser").equals("firefox") ) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        driver.manage().deleteAllCookies();

        driver.manage().window().maximize();
        driver.get(prop.getProperty("Base_QA_URL"));

driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

public static void loadEnv() throws IOException {
// creating a connection with Env properties
    FileInputStream fis = new FileInputStream("C:\\Users\\PropaDatta\\IdeaProjects\\cucumber-project\\src\\main\\resources\\env.properties");
     prop = new Properties();
    prop.load(fis);


}



  public static void closeBrowser (){

       driver.quit();
   }

//    public static WebDriver driver;
//
//   public static void setDriver(WebDriver driverInstance) {
//       driver = driverInstance;
//    }
//
//    public static WebDriver getDriver() {
//        return driver;
//    }
}
