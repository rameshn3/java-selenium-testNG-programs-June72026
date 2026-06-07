package testngPrograms;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Date;


public class HighlightAndTypeWoSendKeys {

    private static WebDriverWait wait=null;
    private static WebDriver driver=null;
    private WebDriverUtils utils=null;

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

        utils = new WebDriverUtils(driver);
    }

    @BeforeMethod(alwaysRun = true)
    public void openApplication(){

        //launch the application
        driver.get("https://www.amazon.in/");

        wait.until(ExpectedConditions.titleContains("Amazon"));

    }


    @Test
    public void highlightAndTypeWoSendKeysTest() throws InterruptedException {

        //create an object for Actions class
        Actions act = new Actions(driver);

        //identify the search editbox
        WebElement srch_editbox = driver.findElement(By.id("twotabsearchtextbox"));
        //highlight the element
        utils.highLightElement1(driver, srch_editbox);
        //type the value in search editbox
        utils.setAttribute(srch_editbox, "value", "headphones");
        //Press Enter key on the element
        srch_editbox.sendKeys(Keys.ENTER);

        //press PAGEDOWN from keywboard
        act.sendKeys(Keys.PAGE_DOWN).perform();
        Thread.sleep(3000);
        act.sendKeys(Keys.PAGE_UP).perform();
        Thread.sleep(5000);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }

    /**
     * Taking the entire browser screenshot
     *
     * @param screenName
     * @throws IOException
     */
    private static void captureScreenshot(String screenName) throws IOException {

        // take screenshot
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // create Object for Date class
        String fileName = screenName + "-"
                + new Date().toString()
                .replace(":", "-")
                .replace(" ", "-")
                + ".jpg";
        Path screenshotDir = Paths.get(
                System.getProperty("user.dir"),
                "src/test/resources",
                "screenshots");

        Files.createDirectories(screenshotDir);

        Path destination =
                screenshotDir.resolve(fileName);

        Files.copy(
                src.toPath(),
                destination,
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println(
                "Screenshot saved at: "
                        + destination);
    }

    /**
     * taking the element screenshot
     *
     * @param element
     * @param screenName
     * @throws IOException
     */
    private static void captureScreenshot(WebElement element, String screenName) throws IOException {

        // take screenshot
        File src = ((TakesScreenshot) element).getScreenshotAs(OutputType.FILE);

        // create Object for Date class
        String fileName = screenName + "-"
                + new Date().toString()
                .replace(":", "-")
                .replace(" ", "-")
                + ".jpg";
        Path screenshotDir = Paths.get(
                System.getProperty("user.dir"),
                "src/test/resources",
                "screenshots");

        Files.createDirectories(screenshotDir);

        Path destination =
                screenshotDir.resolve(fileName);

        Files.copy(
                src.toPath(),
                destination,
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println(
                "Screenshot saved at: "
                        + destination);
    }



}
