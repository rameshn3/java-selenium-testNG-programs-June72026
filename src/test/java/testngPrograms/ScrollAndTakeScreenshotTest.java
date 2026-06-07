package testngPrograms;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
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


public class ScrollAndTakeScreenshotTest {

    private static WebDriverWait wait=null;
    private static WebDriver driver=null;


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

    @BeforeMethod(alwaysRun = true)
    public void openApplication(){

        //launch the application
        driver.get("https://www.amazon.in/");

        wait.until(ExpectedConditions.titleContains("Amazon"));

    }


    @Test
    public void scollCaptueScreenshotTest() throws InterruptedException, IOException {
    Reporter.log("type the value",true);
        WebElement searchEdibox = driver.findElement(By.id("twotabsearchtextbox"));
        searchEdibox.clear();
        searchEdibox.sendKeys("Iphone 17");
        //Press ENTER key
        searchEdibox.sendKeys(Keys.ENTER);

        // submiting on the searchEditbox
      //  searchEditbox.submit();

        wait.until(ExpectedConditions.titleContains("Amazon.in : Iphone 17"));
        wait.until(ExpectedConditions
                .presenceOfElementLocated(By.xpath("//div[contains(@class,'s-breadcrumb')]/h2")));

        // scroll for few pixels
        JavascriptExecutor jsx = (JavascriptExecutor) driver;
        // scrolldown
        jsx.executeScript("window.scrollBy(0,3500)", "");
        // takes screenshot of entire page
        captureScreenshot("scrolldownusingJSExecutor");
        Thread.sleep(2000);
        // scrollUP
        jsx.executeScript("window.scrollBy(0,-3000)", "");
        // takes screenshot of entire page
        captureScreenshot("scrollUPUsingJSExecutor");
        Thread.sleep(2000);
        //scroll until the element is visible
        WebElement navBackToTop=driver.findElement(By.id("navBackToTop"));
        jsx.executeScript("arguments[0].scrollIntoView(true);", navBackToTop);
        captureScreenshot("scrollForNavbackToTopElmnt");
        Thread.sleep(2000);
        //click on navBackToTop button
        navBackToTop.click();


        //scroll based on Keys Enum
        for(int i=1;i<=10;i++) {
            driver.findElement(By.tagName("body")).sendKeys(Keys.DOWN);

        }
        captureScreenshot("scrollDOWNUsingKEYSDOWNKey");
        Thread.sleep(2000);
        //scrollup using key UP
        for(int i=1;i<=10;i++) {
            driver.findElement(By.tagName("body")).sendKeys(Keys.UP);

        }
        captureScreenshot("scrollUPUsingKEYSUPKey");
        Thread.sleep(2000);

        //take a screemshot of amazon logo
        WebElement amaonlogo=driver.findElement(By.cssSelector("a#nav-logo-sprites"));
        captureScreenshot(amaonlogo, "AmazonLogoScreenshot");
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
