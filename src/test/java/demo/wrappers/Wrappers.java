package demo.wrappers;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    // Enter text into the field
    public static void enterText(ChromeDriver driver, String xpath, String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        element.clear();
        element.sendKeys(text);
    }

    // click an element using JavaScriptExecutor(for radioButton, checkBox, etc.)
    public static void clickJavaScript(ChromeDriver driver, String xpath, String text) {
        WebElement element = driver.findElement(By.xpath(xpath));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }

    // Click on an Element
    public static void clickElement(ChromeDriver driver, String xpath) {
        WebElement element = driver.findElement(By.xpath(xpath));
        element.click();
    }

    // Click on an element in dropDown using loop
    public static void dropDownClickByLoop(ChromeDriver driver, String xpathForListItems, String dropDownText) {
        List<WebElement> elements = driver.findElements(By.xpath(xpathForListItems));
        for (WebElement element : elements) {
            if (element.getText().trim().equalsIgnoreCase(dropDownText.trim())) {
                element.click();
                break;
            }
        }
    }

    // Get epoch time as a string
    public static String getEpochTimeString() {
        long epoch = System.currentTimeMillis() / 1000;
        return String.valueOf(epoch);
    }

    // Get date 7 days ago in dd/mm/yyyy format
    public static String getDateSevenDaysAgo() {
        LocalDate SevenDaysAgo = LocalDate.now().minusDays(7);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return SevenDaysAgo.format(formatter);
    }

    // Get current time in readable format
    public static String getCurrentTimeInReadable() {
        LocalTime time = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        return time.format(formatter);

    }
}
