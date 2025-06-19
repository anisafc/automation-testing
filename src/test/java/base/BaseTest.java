package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    WebDriver driver;

    @BeforeMethod
    public void setUp(){
        initDriver();
        CommonSteps commonSteps = new CommonSteps(driver);
        commonSteps.loginToDashboard();
        /*driver = new ChromeDriver();
        driver.manage().window().maximize();*/
    }

    public void initDriver(){
        switch (System.getProperty("browser", "chrome").toLowerCase()){
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.addArguments("--private");
                driver = new FirefoxDriver();
                driver.manage().window().maximize();
                break;
            case "edge":
                //Initilize Edge Driver
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--inprivate");
                driver = new EdgeDriver();
                driver.manage().window().maximize();
                break;
            default:
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--incognito");
                driver = new ChromeDriver();
                driver.manage().window().maximize();
                break;
        }
    }

    public WebDriver getDriver(){
        return driver;
    }

    @AfterMethod
    public void tearDown(){
        if (driver != null) {
            driver.quit();
        }
    }



}
