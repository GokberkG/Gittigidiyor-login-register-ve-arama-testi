package org.test.driver;

import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

public class Driver {
    public static WebDriver driver;
    @Before
    public void before(){
        System.setProperty("webdriver.chrome.driver","C:\\Users\\user\\IdeaProjects\\Test\\chromedriver.exe");
        DesiredCapabilities desiredCapabilities=new DesiredCapabilities();
        ChromeOptions chromeOptions=new ChromeOptions();
        chromeOptions.addArguments("--disable-notifications");
        chromeOptions.addArguments("disable-infobars");
        chromeOptions.addArguments("disable-translate");
        chromeOptions.merge(desiredCapabilities);
        driver= new ChromeDriver(chromeOptions);
        driver.manage().window().maximize();
        driver.get("https://www.gittigidiyor.com/uye-girisi?s=1");
    }
}
