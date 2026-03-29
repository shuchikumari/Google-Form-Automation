package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.annotations.VisibleForTesting;
import org.testng.annotations.BeforeTest;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    WebDriverWait wait;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */

    @BeforeTest
    public void startBrowser() {

        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

        wait.until(
                driver -> ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete"));
    }

    @Test
    public void testCase01() throws InterruptedException {

        // Enter Name
        WebElement nameInputBox = driver.findElement(By.xpath("//div[contains(@class,'k3kHxc')]//input"));
        wait.until(ExpectedConditions.elementToBeClickable(nameInputBox));

        Wrappers.enterText(nameInputBox, "Crio Learner");
        System.out.println("Crio Learner");


        // Enter Practicing Automation
        WebElement practicingAutomationTextBox = driver
                .findElement(By.xpath("//textarea[contains(@class,'KHxj8b tL9Q4c')]"));
        String practicingAutomationText = "I want to be the best QA Engineer!";
        String epochTimeString = Wrappers.getEpochTime();

        Wrappers.enterText(practicingAutomationTextBox, practicingAutomationText + "" + epochTimeString);
         System.out.println("I want to be the best QA Engineer!"+ epochTimeString);

        // Select Years of Experience

        Wrappers.radiobutton(driver, "0 - 2");
        System.out.println("Have an experience of 0-2 years");

        // Select Skills
        
        Wrappers.checkBoxButton(driver, "Java");
        Wrappers.checkBoxButton(driver, "Selenium");
        Wrappers.checkBoxButton(driver, "TestNG");
        System.out.println("Have skills with Java,Selenium and TestNG");

        // Select How to be Addressed
        
        WebElement dropDownArrow = driver.findElement(By.xpath("//div[contains(@class,'DEh1R')]"));
        Wrappers.clickOnElement(driver, dropDownArrow);
        Wrappers.dropdown(driver, "Ms");
        

       
        

        // Enter the date 7 days ago

        WebElement dateInputBox = driver.findElement(By.xpath("//div[contains(@class,'A6uyJd')]//input"));
        Wrappers.clickOnElement(driver, dateInputBox);
        String sevenDaysAgoDate = Wrappers.getDate7DaysAgo(7);

        Wrappers.enterText(dateInputBox, sevenDaysAgoDate);

        // Enter Time in Hour and Minute

        WebElement hourTime = driver.findElement(By.xpath("//input[(@aria-label='Hour')]"));
        WebElement minuteTime = driver.findElement(By.xpath("//input[(@aria-label='Minute')]"));

        Wrappers.enterText(hourTime, "07");
        Wrappers.enterText(minuteTime, "30");

        

        // Submit the form
        WebElement submitButton = driver.findElement(By.xpath("//span[text()='Submit']"));
        Wrappers.clickOnElement(driver, submitButton);

        

        // Successful Message

        WebElement successfulMessaElement = driver.findElement(By.xpath("//div[contains(@class, 'vHW8K')]"));
        Assert.assertEquals("Thanks for your response, Automation Wizard!",successfulMessaElement.getText());

    }

    @AfterTest
    public void endTest() {
        driver.close();
        driver.quit();

        //happy coding
    }
}