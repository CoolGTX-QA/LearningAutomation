package SeleniumPractise;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NaviagationTest {

    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\singhkuljeet\\Documents\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //Convenient
        driver.get("https://selenium.dev");

        //Longer way
        driver.navigate().to("https://selenium.dev");
        String title = driver.getTitle();
        assertEquals(title, "Selenium");

        //Back
        driver.navigate().back();
        title = driver.getTitle();
        Thread.sleep(6000);
        assertEquals(title, "Selenium");

        //Forward
        driver.navigate().forward();
        title = driver.getTitle();
        Thread.sleep(6000);
        assertEquals(title, "Selenium");

        //Refresh
        driver.navigate().refresh();
        title = driver.getTitle();
        Thread.sleep(6000);
        assertEquals(title, "Selenium");

        driver.quit();
    }

    private static void assertEquals(String title, String selenium) {
        if (!title.equals(selenium)) {
            throw new AssertionError("Titles do not match! Expected: " + selenium + ", but got: " + title);
    }
}

}
