package testngPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.*;

import java.time.Duration;

public class ParametersAndDependsOnMethodsTest {

    private WebDriverWait wait=null;
    private WebDriver driver=null;

    @Parameters({"browser"})
    @BeforeClass
    public void launchBrowser(@Optional("chrome") String browser){
        if(browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();


        } else if (browser.equalsIgnoreCase("msedge")) {
            driver = new EdgeDriver();

        }
        //maximize th window
        driver.manage().window().maximize();
        //add impliciti wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //explicitwait
        wait = new WebDriverWait(driver,Duration.ofMillis(30000));
    }

    @Test(alwaysRun = true)
    public void openApplication(){

        //launch the application
        driver.get("https://www.saucedemo.com/");

        wait.until(ExpectedConditions.titleContains("Swag Labs"));

    }

    @Parameters({"username","password"})
    @Test(dependsOnMethods = "launchBrowser")
    public void loginTest(String username,String password) throws InterruptedException {
        WebElement usernameField = driver.findElement(By.cssSelector("[data-test='username']"));
        //clear the content in editbox
        usernameField.clear();
        //type the value
        usernameField.sendKeys(username);
        WebElement passwordField = driver.findElement(By.cssSelector("[data-test='password']"));
        passwordField.clear();
        passwordField.sendKeys(password);
        driver.findElement(By.cssSelector("[data-test='login-button']")).click();
        Thread.sleep(5000);

            //validate invntory page
            Reporter.log("validate invntory page",true);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Products']")));
            String titleProduct = driver.findElement(By.cssSelector("[data-test='title']")).getText();
            Assert.assertEquals(titleProduct,"Products");
            Reporter.log("Login Successful for  user "+username,true);
    }

@Test(dependsOnMethods = "loginTest")
public void logoutTest(){
    //click on hamburger menu
    driver.findElement(By.cssSelector("#react-burger-menu-btn")).click();
    //wait for the logout link
    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Logout']")));
    //click on logout link
    driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
    //validate the logout

    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='login-button']")));
    //assert the saucdemo url
    Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
    Reporter.log("Logout Successful for  user",true);
}


    @AfterClass(alwaysRun = true)
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }
}
