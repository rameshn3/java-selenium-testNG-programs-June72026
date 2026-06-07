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
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RegistrationPageActions {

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
        driver.get("https://www.rediff.com/");

        wait.until(ExpectedConditions.titleContains("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus"));

        //get page title
        System.out.println("current page title:"+driver.getTitle());

        //navigate to egistraton page

        WebElement createAccountLink= wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Create Account")));

        if(createAccountLink.isDisplayed()&&createAccountLink.isEnabled()){
            createAccountLink.click();
        }

    }

    @Test
    public void basicElementActions(){
    //wait for the registration page title
      wait.until(ExpectedConditions.titleIs("Rediffmail Free Unlimited Storage"));
        Assertions.assertEquals("Rediffmail Free Unlimited Storage",driver.getTitle());
        //type the fullnam value
        driver.findElement(By.xpath("//input[@placeholder='Enter your full name']")).clear();
        driver.findElement(By.xpath("//input[@placeholder='Enter your full name']")).sendKeys("Ramesh CH");
        WebElement femaleRadioBtn = driver.findElement(By.cssSelector("input[type='radio'][value='f']"));

        if(!femaleRadioBtn.isSelected()){
            femaleRadioBtn.click();
        }
        //check the checkbox
        WebElement alterrnateIdCheckbox = driver.findElement(By.cssSelector("input[name*='chk_altemail']"));

        if(!alterrnateIdCheckbox.isSelected()){
            alterrnateIdCheckbox.click();
        }

    }


    @Test
    public void selectDOBOption(){

        selectOption(By.cssSelector("select[name*='DOB_Day']"), "20");

        //month
        selectOption(By.cssSelector("select[name*='DOB_Month']"), "AUG");

        //yea
        selectOption(By.cssSelector("select[name*='DOB_Year']"), "2015");

    }

    private static void selectOption(By by, String optonTxt){
        //1)identify the dropdown and assign it to a WebElement type varaible
        WebElement dropdownnameref=driver.findElement(by);

        //2)fetch all the dropdown options using findElements API and
      //  tagName -option and store in List type collection
        List<WebElement> opts=dropdownnameref.findElements(By.tagName("option"));

        //for(datatype varname:collectionname){}
        for(WebElement o:opts){
            //print each dropdown option text
            System.out.println(o.getText());

            if(o.getText().equals(optonTxt)){
                //select it
                o.click();
                break;
            }
        }
    }

    @AfterAll
    public static void closeBrowser(){
        driver.close();
    }

}
