package junitprograms;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class IFramesDemo {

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
        //click on Frames link
        driver.findElement(By.linkText("Frames")).click();
        wait.until(ExpectedConditions.urlContains("/frames"));
        //
        String headerTxt =  driver.findElement(By.cssSelector("#content > div.example > h3")).getText();
        Assertions.assertEquals(headerTxt,"Frames");

    }


    @Test
    public void iframeTest() throws InterruptedException {

        //click on 'iframes' link
        driver.findElement(By.xpath("//a[normalize-space()='iFrame']")).click();

        wait.until(ExpectedConditions.urlContains("/iframe"));

        //click on close button
        driver.findElement(By.xpath("//button[contains(@class,'tox-notification__dismiss')]")).click();

        //switch to child frame
        switchToFrame(driver.findElement(By.id("mce_0_ifr")));
        String bodyTxt = driver.findElement(By.cssSelector("#tinymce > p")).getText();
        Assertions.assertEquals(bodyTxt,"Your content goes here.");

        //navigate back to original position
        driver.switchTo().defaultContent();

    }


    public void switchToFrame(WebElement frameElement) {
        try {
            if (frameElement.isDisplayed()) {
                driver.switchTo().frame(frameElement);
                System.out.println("Navigated to frame with element "+ frameElement);
            } else {
                System.out.println("Unable to navigate to frame with element "+ frameElement);
            }
        } catch (NoSuchFrameException e) {
            System.out.println("Unable to locate frame with element " + frameElement + e.getStackTrace());
        } catch (StaleElementReferenceException e) {
            System.out.println("Element with " + frameElement + "is not attached to the page document" + e.getStackTrace());
        } catch (Exception e) {
            System.out.println("Unable to navigate to frame with element " + frameElement + e.getStackTrace());
        }
    }

    @AfterAll
    public static void closeBrowser(){
        driver.quit();
    }

}
