package basicprograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class FirstProgram {

    public static void main(String[] args) {
        //interface refvariable = new implemetedClass();
        WebDriver driver = new ChromeDriver(); //will open chrome browser

        //open the application url
        driver.get("http://linkedin.com");

        //get the page title
        String pgTitle = driver.getTitle();
        System.out.println("current page title :"+pgTitle);
        //fetch current page absolute url
        String absUrl = driver.getCurrentUrl();
        System.out.println("current page url :"+absUrl);

        //fetch current page html source code
        String src = driver.getPageSource();

        //fetch current pag window id
        String pid = driver.getWindowHandle();
        System.out.println("current page window id :"+pid);
        //fetch all the opened window ids
        Set<String> handles = driver.getWindowHandles();
        System.out.println("set collection window ids:"+handles);

        //close the browser
        driver.close();

        //close all the windows
      //  driver.quit();



    }
}
