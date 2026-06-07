package testngPrograms;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;


public class HandlingTableTest {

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



    @BeforeMethod
    public void setupTest() {
        //open the herokuapp application
        driver.get("https://the-internet.herokuapp.com/");
        //waiting fo the pag title
        wait.until(ExpectedConditions.titleContains("The Internet"));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("h1.heading")));
        String headerTxt = driver.findElement(By.cssSelector("h1.heading")).getText();
        Assert.assertEquals("Welcome to the-internet", headerTxt);
        // check whether Sortable Data Tables link is avaiable or not
        try {
            WebElement sortableTableLink = driver.findElement(By.partialLinkText("Sortable Data Tables"));
            Assert.assertTrue(sortableTableLink.isDisplayed());
            sortableTableLink.click();
        } catch (NoSuchElementException e) {

            e.printStackTrace();
        }
    }

    @Test
    public void handlingTable() {
        //wait for the DataTable page
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("div.example > h3")));


        //fetch all the columns
        List<WebElement>columnsList=driver.findElements(By.xpath("//table[@id='table1']/thead/tr/th"));
        System.out.println("no of columns in table:"+columnsList.size());
        for(WebElement col:columnsList) {
            System.out.println("column name is:"+col.getText());
        }

        //fetch all the rows in the table
        List<WebElement>rowsList=driver.findElements(By.xpath("//table[@id='table1']//tbody/tr"));
        System.out.println("no of rows in table:"+rowsList.size());
        for(WebElement row:rowsList) {
            System.out.println("Rows data "+row.getText());
        }
        System.out.println("***************************************************");
        //iterate al lthe rows and columns
        for(int i=1;i<=rowsList.size();i++) {
            List<WebElement>columnsList1=driver.findElements(By.xpath("//table[@id='table1']/tbody/tr[1]/td"));
            for(int j=1;j<=columnsList1.size();j++) {
                System.out.println(i+"row "+j+" columns cell data:"+getTableCellData(i, j));
            }
        }
        System.out.println("***************************************************");
        /**
         * //*[@id="table1"]/tbody/tr[2]/td[3]
         * //*[@id="table1"]/tbody/tr[1]/td[3]
         */

        System.out.println("cell data 2nd ow 3 col:"+getTableCellData(2,3));
        System.out.println("cell data 3rd  ow 4 col:"+getTableCellData(3,4));

    }

    private String getTableCellData(int row,int col) {
        String data=driver.findElement(By.xpath("//*[@id='table1']/tbody/tr["+row+"]/td["+col+"]")).getText();
        return data;
    }

    @AfterClass(alwaysRun = true)
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }


}
