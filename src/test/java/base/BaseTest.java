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
    //WebDriver driver;

    protected static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    @BeforeMethod
    public void setUp(){
        initDriver();
        CommonSteps commonSteps = new CommonSteps(getDriver());
        commonSteps.loginToDashboard();
        /*driver = new ChromeDriver();
        driver.manage().window().maximize();*/
    }

    public void initDriver(){
        WebDriver driver;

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
        driverThreadLocal.set(driver);
    }

    public WebDriver getDriver(){
        return driverThreadLocal.get();
    }


    @AfterMethod
    public void tearDown(){
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
        }
    }



}
