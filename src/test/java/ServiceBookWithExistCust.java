import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class ServiceBookWithExistCust {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver;

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        driver.get("http://localhost/mahaposh/services/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
//        WebElement acceptButton = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//div[@class='cky-notice-btn-wrapper']/button[@class='cky-btn cky-btn-accept' and @aria-label='Accept All']")
//                )
//        );
//
//        acceptButton.click();
//
//        System.out.println("Cookie popup handled successfully.");

        //Click On Book service Button
        WebElement bookServiceButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Book Service')]")));
        //bookServiceButton.click();
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                bookServiceButton);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                bookServiceButton);
        System.out.println("successfully clicked on book button on container");

        //book from details screen
        WebElement bookButton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='psb-btn psb-btn-book']")));
        bookButton.click();
        System.out.println("successfully clicked on book button on details screen");

//       //Select Service Type
//        WebElement selectServiceType=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@id='psb-service-type']/option[@value='online']")));
//        selectServiceType.click();
//        System.out.println("clicked on selected service type online");
//        Thread.sleep(15000);
//
//       //Select Date
////        WebElement selectDate=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='psb-calendar-date available' and @data-date='19']")));
////        selectDate.click();
////        System.out.println("clicked on selected date 18");
//        WebElement selectDate = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//div[@class='psb-calendar-date available' and @data-date='20']")
//                )
//        );
//
//        ((JavascriptExecutor) driver).executeScript(
//                "arguments[0].scrollIntoView({block:'center'});",
//                selectDate
//        );
//
//        wait.until(ExpectedConditions.elementToBeClickable(selectDate));
//
//        selectDate.click();
//
//
//
//        //select Time
//        WebElement selectTime=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='psb-time-slot' and @data-time='2:00 PM']")));
//        selectTime.click();
//        System.out.println("clicked on selected time 2:00 PM");
//
//        //Click on confirm booking
//        WebElement confirmBooking=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='psb-confirm-booking']")));
//        confirmBooking.click();
//        System.out.println("successfully clicked on confirm booking button");
//
//        //Trainer Selection
//        WebElement selectTrainer=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class='psb-btn primary btn-book' and @data-trainer-id='1']")));
//        selectTrainer.click();
//        System.out.println("Shreya K Selected");
//
//
//        //Login To proceed
//        WebElement loginToProceed=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='psb-auth-btn-text' and text()='Login to Proceed']")));
//        loginToProceed.click();
//        System.out.println("successfully clicked on login to Proceed");

        // Select Service Type
        WebElement serviceDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("psb-service-type")));

        Select serviceType = new Select(serviceDropdown);
        serviceType.selectByValue("online");

        System.out.println("Selected service type: Online");

// Select Date
        WebElement selectDate = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(@class,'psb-calendar-date') and " +
                                "contains(@class,'available') and @data-date='19']")));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                selectDate);


        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                selectDate);

        Thread.sleep(10000);

        System.out.println("Selected date");

// Select Time
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[contains(@class,'psb-time-slot')]")));

        WebElement selectTime = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(@class,'psb-time-slot') and @data-time='1:00 PM']")));

//        selectTime.click();










//        WebElement selectTime = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.xpath("//div[contains(@class,'psb-time-slot') and @data-time='03:00 PM']")));
//
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                selectTime);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                selectTime);

        System.out.println("Selected time");
        Thread.sleep(10000);

// Confirm Booking
        WebElement confirmBooking = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("psb-confirm-booking")));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                confirmBooking);

        System.out.println("Clicked Confirm Booking");

// Trainer Selection
        WebElement selectTrainer = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@class,'btn-book') and @data-trainer-id='32']")));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                selectTrainer);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                selectTrainer);

        System.out.println("Trainer selected");
        Thread.sleep(80000);

// Login To Proceed
        WebElement loginToProceed = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[text()='Login to Proceed']")));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                loginToProceed);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                loginToProceed);

        System.out.println("Clicked Login to Proceed");
        Thread.sleep(50000);

        //Register
        WebElement newUserRegister=wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("psb-auth-email")));
        newUserRegister.sendKeys("mycus11@yopmail.com");
        System.out.println("Entered email for registration");

        //Send Verification code
        WebElement sendVerificationCode = wait.until(ExpectedConditions.elementToBeClickable(By.id("psb-send-otp-btn")));
        sendVerificationCode.click();
        Thread.sleep(50000);
        System.out.println("OTP sent");



        //Verify OTP
        driver.findElement(By.id("psb-verify-otp-btn"))
                .click();
        Thread.sleep(60000);
        System.out.println("OTP verified successfully");

//        //Add Mobile
//        driver.findElement(By.id("psb-auth-phone")).sendKeys("7350317705");
//        Thread.sleep(10000);
//        System.out.println("Mobile number added successfully");

//        //Continue to Checkout
//        driver.findElement(By.id("psb-complete-profile-btn")).click();
//        Thread.sleep(30000);
//        System.out.println("Clicked on Continue to Checkout");

//        //Add GST
//        driver.findElement(By.id("psb-gstin")).sendKeys("27AAGCT3832N1ZW");
//        Thread.sleep(10000);
//        System.out.println("GST number added successfully");


        //Confirm Payment
        WebElement confPay = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//aside[@class='c-summary c-checkout-summary']//button[@type='button']")));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                confPay);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                confPay);
        Thread.sleep(20000);

        //Payment Mode

        WebElement payMode=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='scroll-container']//span[@class='mr-1 truncate font-medium' and @data-testid='Wallet' ]")));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                payMode);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                payMode);
        System.out.println("Payment mode selected");





    }


}