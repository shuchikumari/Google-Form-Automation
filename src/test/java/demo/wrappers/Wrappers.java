package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */

    


    public static void enterText(WebElement element, String text){

        element.clear();
        element.sendKeys(text);
    }

    public static void radiobutton(ChromeDriver driver , String radiobuttontext){

        WebElement element = driver.findElement(By.xpath("//span[contains(@class, 'OvPDhc') and contains(text() ,'" + radiobuttontext + "')]"));
        element.click();
    }

    public static void checkBoxButton(ChromeDriver driver , String checkBoxbuttontext){

        WebElement element = driver.findElement(By.xpath("//span[contains(@class, 'n5vBHf OIC90c') and contains(text() , '"+checkBoxbuttontext+"')]"));
        element.click();
    }

    public static void dropdown(ChromeDriver driver , String dropDownText){
           
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        By optionLocator = By.xpath("//div[contains(@class,'OIC90c') and @role ='option']//span[contains(text(),'"+ dropDownText +"')]");
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(optionLocator));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();

    }

    public static void clickOnElement(ChromeDriver driver , WebElement element){

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();" , element); 
    }

    public static String getDate7DaysAgo(int days){

        LocalDate currentDate = LocalDate.now(); //current date

        LocalDate date7daysago = currentDate.minusDays(days); // date 7 days ago

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy"); // defining the desired format

        String formattedDate = date7daysago.format(formatter);

        return formattedDate;

    }

    public static String getEpochTime(){

        long epochTime = System.currentTimeMillis()/1000;
        String epochTimeString = String.valueOf(epochTime);

        return epochTimeString;
    }
}
