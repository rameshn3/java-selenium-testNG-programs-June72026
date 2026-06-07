package junitprograms;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class GetElementMethodsDemo {

    private static WebDriver driver=null;
    private static WebDriverWait wait= null;

    @BeforeAll
    public static void setup(){
        driver = new ChromeDriver();
        //maximize th window
        driver.manage().window().maximize();
        //add impliciti wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //explicitwait
        wait = new WebDriverWait(driver,Duration.ofMillis(30000));
        //launch the application
        driver.get("https://testautomationpractice.blogspot.com/");

        wait.until(ExpectedConditions.titleContains("Automation Testing Practice"));

        //get page title
        System.out.println("current page title:"+driver.getTitle());
        //wait for the registration page title
        Assertions.assertEquals("Automation Testing Practice",driver.getTitle());

    }

    @Test
    public void getElementValues() throws InterruptedException {

        //type the fullnam value
       String headerTtitl = driver.findElement(By.className("title")).getText();
        System.out.println("header title is:"+headerTtitl);

        //getAttribute
        WebElement guiLink = driver.findElement(By.linkText("GUI Elements"));
        System.out.println("gui link url:"+guiLink.getAttribute("href"));

        //getCssValue
        System.out.println("color of the guilink:"+guiLink.getCssValue("color"));
        System.out.println("text-decoration of the guilink:"+guiLink.getCssValue("text-decoration"));
        System.out.println("font of the guilink:"+guiLink.getCssValue("font"));

        //get elemnt height / width
        System.out.println("height : "+guiLink.getRect().getHeight());
        System.out.println("width : "+guiLink.getRect().getWidth());

        //points -x /y
        System.out.println("xcoordinate : "+guiLink.getRect().getX());
        System.out.println("y coordinate : "+guiLink.getRect().getY());

        //get tag name
        System.out.println("gui tag name:"+guiLink.getTagName());

    }



    @AfterAll
    public static void closeBrowser(){
        driver.quit();
    }

}
