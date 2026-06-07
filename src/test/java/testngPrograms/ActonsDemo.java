package testngPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

public class ActonsDemo {

    private WebDriverWait wait=null;
    private WebDriver driver=null;

    @Parameters("browser")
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








    @Test
    public void dragAndDropTest() throws InterruptedException, IOException {
        Reporter.log("open the jqueryui app",true);
        driver.get("https://jqueryui.com/droppable/");
        wait.until(ExpectedConditions.titleIs("Droppable | jQuery UI"));

        //switch to Iframe
        driver.switchTo().frame(0);
        //driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
        //identify the source
        WebElement src=driver.findElement(By.id("draggable"));
        //identify the target element
        WebElement tgt=driver.findElement(By.id("droppable"));

        //create object for Actions class
        Actions act = new Actions(driver);
        //drag the source element to target element then release
        act.dragAndDrop(src, tgt).perform();
        //click and hold the source element
      /*  act.clickAndHold(src).perform();
        //move the source element to target element
        act.moveToElement(tgt).perform();
        //release the mouse at target element
        act.release().perform();*/

        Thread.sleep(3000);

    }

     @Test
    public void dragAndDropByTest() throws InterruptedException {
        // open the google.com
        driver.get("https://jqueryui.com/draggable/");
        wait.until(ExpectedConditions.titleIs("Draggable | jQuery UI"));

        //switch to Iframe
        //driver.switchTo().frame(0);
        driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
        //identify the source
        WebElement src=driver.findElement(By.id("draggable"));

        //create object for Actions class
        Actions act = new Actions(driver);
        //drag the source element to x,y coordinate place
       // act.dragAndDropBy(src,100,120).perform();
        //click and hold the source element
		act.clickAndHold(src).perform();
		//move the source element to target element
		act.moveByOffset(100, 120).perform();
		//release the mouse at target element
		act.release().perform();

        Thread.sleep(3000);

    }

    @Test
    public void menuHandlingyTest() throws InterruptedException {
        //create Object for SoftAssert class
        SoftAssert sa=new SoftAssert();
        //open the url
        driver.get("https://jqueryui.com/menu/");
        wait.until(ExpectedConditions.titleContains("Menu | jQuery UI"));
        sa.assertTrue(driver.getPageSource().contains(driver.getTitle()));
        //switch to iframe based on position
        driver.switchTo().frame(0);

        //Create Object for Actions class
        Actions act=new Actions(driver);
        //identify the Music menu
        WebElement musicMenu=driver.findElement(By.id("ui-id-9"));
        sa.assertTrue(musicMenu.isDisplayed(),"music menu is not available");
        //move to the About element
        act.moveToElement(musicMenu).perform();


        //identify the Music menu
        WebElement rockSubMenu=driver.findElement(By.id("ui-id-10"));

        wait.until(ExpectedConditions.visibilityOf(rockSubMenu));
        sa.assertTrue(rockSubMenu.isDisplayed(),"rocksubmenu is not available");
        //move to the About element
        act.moveToElement(rockSubMenu).perform();

        //identify the Music ->rock-->classic submenu
        WebElement classicSubMenu=driver.findElement(By.id("ui-id-12"));

        wait.until(ExpectedConditions.visibilityOf(classicSubMenu));
        sa.assertTrue(classicSubMenu.isDisplayed(), "classic SubMenu is not available");
        //move to the About element
        // act.moveToElement(classicSubMenu).perform();
        act.click(classicSubMenu).perform();
        sa.assertAll();
        Thread.sleep(3000);

    }

    @Test
    public void compositeActionsTest() throws InterruptedException {
        //open the url
        driver.get("https://jqueryui.com/autocomplete/");
        wait.until(ExpectedConditions.titleContains("Autocomplete | jQuery UI"));

        //switch to internal frame
        driver.switchTo().frame(0);

         //identify the email editbox
        Thread.sleep(3000);
        WebElement tagseditbox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("tags")));
        //create an object for Actions class
        Actions act=new Actions(driver);

        //composite actions
        Action cmpActions=act.click(tagseditbox)
                .keyDown(Keys.SHIFT)
                .sendKeys(tagseditbox, "selenium")
                .keyUp(Keys.SHIFT)
                .doubleClick(tagseditbox)
                .contextClick().build();
        cmpActions.perform();
        Thread.sleep(3000);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }





}
