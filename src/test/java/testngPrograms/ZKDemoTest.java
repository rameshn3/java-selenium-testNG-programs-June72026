package testngPrograms;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.*;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class ZKDemoTest {

    WebDriver driver;
    WebDriverWait wait;


    @BeforeSuite
    public void beforeSuite(){
        Reporter.log("I am in before Suite annotated block",true);
    }

    @AfterSuite
    public void afterSuite(){
        Reporter.log("I am in after Suite annotated block",true);
    }

    @BeforeTest
    public void beforeTest(){
        Reporter.log("I am in before test annotated block",true);
    }

    @AfterTest
    public void afterTest(){
        Reporter.log("I am in After test annotated block",true);
    }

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
        driver.get("https://www.zkoss.org/zkdemo/input");

        wait.until(ExpectedConditions.titleContains("ZK Live Demo - Input"));

    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod(){
        //verify the page title
        wait.until(ExpectedConditions.urlContains("zkdemo/input"));
        Assert.assertEquals(driver.getTitle(),"ZK Live Demo - Input");
    }

    @Test(description="tweet link opened in same tab",priority=1,groups = "regression")
    public void tweetTest(){
        //click on Date and tim epicker in left panel
        driver.findElement(By.linkText("Date and Time Picker")).click();
        wait.until(ExpectedConditions.titleIs("ZK Live Demo - Date and Time Picker"));
        Assert.assertEquals(driver.getTitle(),"ZK Live Demo - Date and Time Picker");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//nav[@id='breadCrumb']/a[2]")));
        //click on twitter link
        driver.findElement(By.className("twitter-share-button")).click();

        //navigate back to paent window
        driver.navigate().back();

        //identify the datepickeinput
        WebElement datePickerInput = driver.findElement(By.className("z-datebox-input"));
        //clear the content
        datePickerInput.clear();
        //type the date
        datePickerInput.sendKeys("5/24/2026");

    }

   // @Test(description = "fetch allbutton nams",enabled = false)
    @Test(description = "fetch allbutton nams",timeOut = 20000,groups = "smoke")
    public void buttonTest() throws InterruptedException {
        //click on Buttton in left panel
        driver.findElement(By.linkText("Button")).click();
        wait.until(ExpectedConditions.titleIs("ZK Live Demo - Button"));
        Assert.assertEquals(driver.getTitle(),"ZK Live Demo - Button");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//nav[@id='breadCrumb']/a[2]")));
       //fetch alll the buttons
        List<WebElement>btnList =  driver.findElements(By.className("z-button"));
        Reporter.log("button size is:"+btnList.size(),true);
        for(WebElement btn:btnList){
            Reporter.log(btn.getText());
            Thread.sleep(1000);
        }

    }

    @Test(description = "check all checkboxes",priority=2,groups = "smoke")
    public void checkboxTest() throws InterruptedException {
        //click on Checkbox in left panel
        driver.findElement(By.linkText("Checkbox")).click();
        wait.until(ExpectedConditions.titleIs("ZK Live Demo - Checkbox"));
        Assert.assertEquals(driver.getTitle(),"ZK Live Demo - Checkbox");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//nav[@id='breadCrumb']/a[2]")));
        //fetch alll the checkboxs into list
        List<WebElement>checkboxList =  driver.findElements(By.xpath("//input[@type='checkbox']"));
        Reporter.log("checkbox size is:"+checkboxList.size(),true);

        for(int i=0;i<checkboxList.size();i++){
            if(!checkboxList.get(i).isSelected()){
                //checkboxList.get(i).click();
                JavascriptExecutor jsx = (JavascriptExecutor) driver;
                jsx.executeScript("arguments[0].click();",checkboxList.get(i));
                Thread.sleep(1000);
            }
        }
        //wait for the elements
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(text(),'You have selected')]/following::span[1]")));

        String selectedCheckboxTxt = driver.findElement(By.xpath("//span[contains(text(),'You have selected')]/following::span[1]")).getText();
        Reporter.log("checked checkbox text is:"+selectedCheckboxTxt,true);


    }

    @Test(description = "radio button test",priority=3,invocationCount = 1,groups = "regression")
    public void radioButtonTest(){
        //click on Radio Button in left panel
        JavascriptExecutor jsx = (JavascriptExecutor) driver;
    jsx.executeScript("arguments[0].click();",driver.findElement(By.linkText("Radio Button")));
       //waitng for the pag title
        wait.until(ExpectedConditions.titleIs("ZK Live Demo - Radio Button"));
        //asserting the pag title
        Assert.assertEquals(driver.getTitle(),"ZK Live Demo - Radio Button");
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//nav[@id='breadCrumb']/a[2]")));

        //select the performance adio button
        driver.findElement(By.xpath("//label[text()='Performance']/preceding::input[1]")).click();
        //wait for the elements
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(text(),'Feature')]/following::span[1]")));

        String featureTxt = driver.findElement(By.xpath("//span[contains(text(),'Feature')]/following::span[1]")).getText();
        Reporter.log("selected radio button feature text is:"+featureTxt,true);

        //select the ZK Sandbox radio button
        driver.findElement(By.xpath("//label[text()='ZK Sandbox']/preceding::input[1]")).click();
        //wait for the elements
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Web Site')]/following::span[1]")));

        String WebSiteTxt = driver.findElement(By.xpath("//span[contains(text(),'Web Site')]/following::span[1]")).getText();
        Reporter.log("selected radio button WebSiteTxt text is:"+WebSiteTxt,true);

        //select the Developer Reference radio button
        driver.findElement(By.xpath("//label[text()='Developer Reference']/preceding::input[1]")).click();
        //wait for the elements
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[contains(text(),'Documentation')]/following::span[1]")));

        String documentationTxt = driver.findElement(By.xpath("//span[contains(text(),'Documentation')]/following::span[1]")).getText();
        Reporter.log("selected radio button Documentation text is:"+documentationTxt,true);


    }



@AfterMethod(alwaysRun = true)
public void afterMethod(){
    //claer the cache
    driver.manage().deleteAllCookies();
    //click on breadcrumb link
    driver.findElement(By.xpath("//nav[@id='breadCrumb']/a[1]")).click();
}

@AfterClass(alwaysRun = true)
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
}

    public static void safeJavaScriptClick(WebDriver driver, WebElement element) {

        try {
            if (element.isEnabled() && element.isDisplayed()) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].click();", element);
            }

        } catch (StaleElementReferenceException se) {
            System.out.println("Element is no more attached to the DOM:");
            se.printStackTrace();
        } catch (NoSuchElementException ne) {
            System.out.println("No Element present in the DOM:");
            ne.printStackTrace();

        } catch (Exception e) {
            System.out.println("Exception is different:");
            e.printStackTrace();
        }

    }


}