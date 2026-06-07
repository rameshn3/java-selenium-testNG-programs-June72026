package junitprograms;

import org.junit.jupiter.api.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class NestedFramesDemo {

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
    public void frameTest() throws InterruptedException {

        //click on 'nested frames link' button
        driver.findElement(By.xpath("//a[normalize-space()='Nested Frames']")).click();

        wait.until(ExpectedConditions.urlContains("/nested_frames"));


        //switch to child frame
        switchToFrame("frame-top", "frame-middle");
        String middleTxt = driver.findElement(By.id("content")).getText();
        Assertions.assertEquals(middleTxt,"MIDDLE");

    }


    private void switchToFrame(String ParentFrame, String ChildFrame) {
        try {
            driver.switchTo().frame(ParentFrame).switchTo().frame(ChildFrame);
            System.out.println("Navigated to innerframe with id " + ChildFrame
                    + "which is present on frame with id" + ParentFrame);
        } catch (NoSuchFrameException e) {
            System.out.println("Unable to locate frame with id " + ParentFrame
                    + " or " + ChildFrame + e.getStackTrace());
        } catch (Exception e) {
            System.out.println("Unable to navigate to innerframe with id "
                    + ChildFrame + "which is present on frame with id"
                    + ParentFrame + e.getStackTrace());
        }
    }

    @AfterAll
    public static void closeBrowser(){
        driver.quit();
    }

}
