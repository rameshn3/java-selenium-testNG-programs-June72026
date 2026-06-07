package junitprograms;

import org.junit.jupiter.api.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AlertDemo {

    private static WebDriver driver=null;
    private static WebDriverWait wait= null;

    @BeforeAll
    public static void setup(){
        //launch the browser
        driver = new ChromeDriver();
        //maximize th window
        driver.manage().window().maximize();
        //add impliciti wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //explicitwait
        wait = new WebDriverWait(driver,Duration.ofMillis(30000));
        //launch the application
        driver.get("https://the-internet.herokuapp.com/");

        wait.until(ExpectedConditions.titleContains("The Internet"));

        //get page title
        System.out.println("current page title:"+driver.getTitle());
        //wait for the registration page title
        Assertions.assertEquals("The Internet",driver.getTitle());
        //click on javascript alerts link
        driver.findElement(By.linkText("JavaScript Alerts")).click();
    }

    @BeforeEach
    public void jsAlertsVerification(){
        wait.until(ExpectedConditions.urlContains("/javascript_alerts"));
        //
       String headerTxt =  driver.findElement(By.cssSelector("#content > div.example > h3")).getText();
       Assertions.assertEquals(headerTxt,"JavaScript Alerts");
    }

    @Test
    public void simpleAlertTest() throws InterruptedException {

        //click on 'click for JS Alert' button
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();

        //switch to alert
        Alert alt = driver.switchTo().alert();
        System.out.println("alert text is:"+alt.getText());
        //click on ok button
        alt.accept();

        VerifyResult("You successfully clicked an alert");
    }


    @Test
    public void handleCOnfirmationDialogTest(){
        //click on 'Click for JS Confirm' button
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();

        //switch to alert
        Alert alt = driver.switchTo().alert();
        System.out.println("alert text is:"+alt.getText());
        //click on ok button
        alt.accept();

        VerifyResult("You clicked: Ok");

        //click confirm cancel button
        //click on 'click for JS Alert' button
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();

        //switch to alert
        Alert alt1 = driver.switchTo().alert();
        System.out.println("alert text is:"+alt1.getText());
        //click on cancel button
        alt1.dismiss();

        VerifyResult("You clicked: Cancel");

    }

    @Test
    public void handlePromptDialogTest(){
        //click on 'Click for JS Prompt' button
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();

        //switch to alert
        Alert alt = driver.switchTo().alert();
        System.out.println("alert text is:"+alt.getText());
        //typ the value
        alt.sendKeys("selenium");

        //click on ok button
        alt.accept();

        VerifyResult("You entered: selenium");

        //click confirm cancel button
        //click on 'Click for JS Prompt' button
        driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();

        //switch to alert
        Alert alt1 = driver.switchTo().alert();
        System.out.println("alert text is:"+alt1.getText());

        //type the value
        alt1.sendKeys("selenium");

        //click on cancel button
        alt1.dismiss();

        VerifyResult("You entered: null");

    }

    @AfterEach
    public void tearDown(){
        //clear the cookies
        driver.manage().deleteAllCookies();
    }

    private void VerifyResult(String expVal){
        String actVal = driver.findElement(By.cssSelector("#result")).getText();
        Assertions.assertEquals(actVal,expVal);
    }

    @AfterAll
    public static void closeBrowser(){
        driver.quit();
    }

}
