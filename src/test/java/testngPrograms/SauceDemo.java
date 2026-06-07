package testngPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class SauceDemo {

    private WebDriverWait wait=null;
    private WebDriver driver=null;

    @BeforeClass(alwaysRun = true)
    public void launchBrowser(){
        driver = new ChromeDriver();
        //maximize th window
        driver.manage().window().maximize();
        //add impliciti wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //explicitwait
        wait = new WebDriverWait(driver,Duration.ofMillis(30000));
        //launch the application
        driver.get("https://www.saucedemo.com/");

        wait.until(ExpectedConditions.titleContains("Swag Labs"));

    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username,String password, String expectedResult) throws InterruptedException {
        WebElement usernameField = driver.findElement(By.cssSelector("[data-test='username']"));
        //clear the content in editbox
        usernameField.clear();
        //type the value
        usernameField.sendKeys(username);
        WebElement passwordField = driver.findElement(By.cssSelector("[data-test='password']"));
        passwordField.clear();
        passwordField.sendKeys(password);
        driver.findElement(By.cssSelector("[data-test='login-button']")).click();
        Thread.sleep(3000);
        if(expectedResult.equals("valid")){
            //validate invntory page
            Reporter.log("validate invntory page",true);
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Products']")));
            String titleProduct = driver.findElement(By.cssSelector("[data-test='title']")).getText();
            Assert.assertEquals(titleProduct,"Products");
            Reporter.log("Login Successful for  user "+username,true);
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
            Reporter.log("Logout Successful for  user "+username,true);
        } else if (expectedResult.equals("Locked")) {
            //fetch error
            String errMsg = driver.findElement(By.cssSelector("[data-test='error']")).getText();
            //verify the error message
            Assert.assertTrue(errMsg.contains("Sorry, this user has been locked out."));
            Reporter.log("Locked user validation passed",true);
        } else if (expectedResult.equals("invalid")) {
            String invalidErrMsg =driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
            //verify the error message
            Assert.assertTrue(invalidErrMsg.contains("Username and password do not match"));
            Reporter.log("Locked user validation passed",true);
        }


    }


    @DataProvider(name="loginData")
    public Object[][] getLoginData(){
        return new Object[][]{
                {"standard_user","secret_sauce","valid"},
                {"locked_out_user","secret_sauce","Locked"},
                {"invalid_user","secret_sauce","invalid"},
                {"performance_glitch_user","secret_sauce","valid"},
                {"error_user","secret_sauce","valid"}
        };
    }
    @AfterClass(alwaysRun = true)
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }
}
