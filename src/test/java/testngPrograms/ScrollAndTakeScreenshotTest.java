package testngPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.*;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class BrokenLinksTest {

    private WebDriverWait wait=null;
    private WebDriver driver=null;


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
        driver.get("https://testautomationpractice.blogspot.com/");

        wait.until(ExpectedConditions.titleContains("Automation Testing Practice"));

    }


    @Test
    public void brokenLinksTest() throws InterruptedException, IOException {
    Reporter.log("fetch all the links from webpage",true);

    List<WebElement> brokenlinksList = driver.findElements(By.tagName("a"));
        for(WebElement link:brokenlinksList){
            String url= link.getAttribute("href");
            verifyLinks(url);
        }


}


    @AfterClass(alwaysRun = true)
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }

    private static void verifyLinks(String url) throws IOException, IOException {
        if (url == null || url.trim().isEmpty()) {
            System.out.println("Skipping null or empty URL");
            return;
        }

        // step1. Create object for URL class
        URL ul = new URL(url);

        // step2:
        HttpURLConnection hc = (HttpURLConnection) ul.openConnection();

        // step3 connect to the url
        hc.connect();

        // step4 - fetch the responseStatusCode & respmessage
        int respCode = hc.getResponseCode();
        // fetch respMessage
        String respMsg = hc.getResponseMessage();
        if (respCode == 200) {
            System.out.println(url+ " link is working fine:" + respCode + " respMsg:" + respMsg);
        } else if (respCode >= 400) {
            System.out.println(url+ " link is broken/not working fine:" + respCode + " respMsg:" + respMsg);
        }

        // step5 -disconnect to the URL
        hc.disconnect();
    }


}
