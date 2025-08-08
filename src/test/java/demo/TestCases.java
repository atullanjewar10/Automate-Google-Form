package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */

    @Test
    public void testCase01() throws InterruptedException {
        System.out.println("Starting Google Form Automation Test...");
        // Enter name
        Wrappers.enterText(driver, "//div[contains(@class,'AgroKb')]//input", "Crio Learner");
        System.out.println("Enter the name : Crio Learner");

        // Enter Why are you practicing Automation?
        String practicingAutomationTxt = "I want to be the best QA Engineer! " + Wrappers.getEpochTimeString();
        Wrappers.enterText(driver, "//textarea[@class='KHxj8b tL9Q4c']", practicingAutomationTxt);

        // Click on Experience(radio button)
        Wrappers.clickJavaScript(driver, "//div[@class='Od2TWd hYsg7c' and @data-value='0 - 2']", "0-2");

        // Click on checkboxes
        Wrappers.clickJavaScript(driver, "//div[@id='i34']","Java");
        Wrappers.clickJavaScript(driver, "//div[@id='i37']", "Selenium");
        Wrappers.clickJavaScript(driver, "//div[@id='i43']", "TestNG");
        Thread.sleep(3000);

        // Select from dropdown to address
        // click on dropdown
        Wrappers.clickJavaScript(driver, "//span[text()='Choose']","Choose");
        Thread.sleep(3000);

        // Select the option
        Wrappers.dropDownClickByLoop(driver, "//div[contains(@class,'ncFHed ')]/div[@role='option']", "Mr");
        Thread.sleep(3000);

        // Enter date 7 days ago
        String dateText = Wrappers.getDateSevenDaysAgo();
        Wrappers.enterText(driver, "//div[contains(@class,'A6uyJd')]//input", Wrappers.getDateSevenDaysAgo());

       
        Wrappers.enterText(driver, "//input[@aria-label='Hour']", "07");
        Wrappers.enterText(driver, "//input[@aria-label='Minute']", "30");

        // click on submit button
        Wrappers.clickElement(driver, "//span[text()='Submit']");
        System.out.println("Submit the Form");

        Thread.sleep(3000);

        // print success message
        WebElement successMessageElement = driver
                .findElement(By.xpath("//div[@class='vHW8K']"));
        System.out.println(successMessageElement.getText());
    }

    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.get("https://forms.gle/wjPkzeSEk1CM7KgGA");

    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

    }
}