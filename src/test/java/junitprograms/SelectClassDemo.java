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

public class SelectClassDemo {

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
    public void selectSingleOption() throws InterruptedException {

        //type the fullnam value
       WebElement countryDropDown = driver.findElement(By.id("country"));

       //create object for Select class
        Select sel = new Select(countryDropDown);

        //select an option by label/visible txt
        sel.selectByContainsVisibleText("United Kingdom");
        Thread.sleep(2000);
        System.out.println("selected option by visible text:"+sel.getFirstSelectedOption().getText());
        //select an option by value attribute
        sel.selectByValue("canada");
        Thread.sleep(2000);
        System.out.println("selected option by value attribute:"+sel.getFirstSelectedOption().getText());
        //selct an option by index
        sel.selectByIndex(4);
        Thread.sleep(2000);

        System.out.println("selected option by index:"+sel.getFirstSelectedOption().getText());

        //fetch all the dropdown optons
        List<WebElement>countriesList = sel.getOptions();

        //how can you select last option from dropdown
        sel.selectByIndex(countriesList.size()-1);



    }


    @Test
    public void selectMultipleOptions(){
        //type the fullnam value
        WebElement colorsDropDown = driver.findElement(By.id("colors"));
        //create object for Select class
        Select sel = new Select(colorsDropDown);

        //select an option by label/visible txt
        sel.selectByContainsVisibleText("Green");

        System.out.println("selected option by visible text:"+sel.getFirstSelectedOption().getText());
        //select an option by value attribute
        sel.selectByValue("blue");

        System.out.println("selected option by value attribute:"+sel.getFirstSelectedOption().getText());
        //selct an option by index
        sel.selectByIndex(4);

        sel.selectByValue("white");

        System.out.println("selected option by index:"+sel.getFirstSelectedOption().getText());

        //fetch all the dropdown optons
        List<WebElement>countriesList = sel.getOptions();

        //how can you select last option from dropdown
        sel.selectByIndex(countriesList.size()-1);
        //fetch only selected options
        List<WebElement>selectedOptions = sel.getAllSelectedOptions();
        System.out.println("selectd options size is:"+selectedOptions.size());

        //deselct an option by label
        sel.deSelectByContainsVisibleText("White");
        sel.deselectByValue("blue");
        sel.selectByIndex(4);
        //fetch only selected options
        List<WebElement>selectedOptions2 = sel.getAllSelectedOptions();
        System.out.println("selectd options size is:"+selectedOptions2.size());

        //deselectAll()
        sel.deselectAll();
        //fetch only selected options
        List<WebElement>selectedOptions3 = sel.getAllSelectedOptions();
        System.out.println("selectd options size is:"+selectedOptions3.size());
    }



    @AfterAll
    public static void closeBrowser(){
        driver.quit();
    }

}
