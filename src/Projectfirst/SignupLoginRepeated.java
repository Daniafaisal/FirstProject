package Projectfirst;


import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SignupLoginRepeated {

    WebDriver driver = new ChromeDriver();
    Random rand = new Random();

    String baseURL  = "https://automationexercise.com/";
    String loginURL = "https://automationexercise.com/login";

    String[] USERNAMES = { "LAYAN", "ZAINA", "MAHDI", "NISREEN", "ABDUALLAH", "MUTHANA", "MOHAMMAD" };

    @BeforeTest
    public void setup() {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(baseURL);
    }

    private String generateRandomEmail() {
        int randomUserIndex = rand.nextInt(USERNAMES.length);
        int randomNumber = rand.nextInt(900000);
        return USERNAMES[randomUserIndex] + randomNumber + "@gmail.com";
    }

    private void doSignup(String email, String password) throws InterruptedException {

        driver.navigate().to(loginURL);

        WebElement nameField  = driver.findElement(By.xpath("//input[@data-qa='signup-name']"));
        WebElement emailField = driver.findElement(By.xpath("//input[@data-qa='signup-email']"));
        WebElement signupBtn  = driver.findElement(By.xpath("//button[@data-qa='signup-button']"));

        nameField.sendKeys("ahmad");
        emailField.sendKeys(email);
        signupBtn.click();

       
        driver.findElement(By.id("id_gender1")).click(); // Mr

        driver.findElement(By.id("password")).sendKeys(password);

        Select days   = new Select(driver.findElement(By.id("days")));
        Select months = new Select(driver.findElement(By.id("months")));
        Select years  = new Select(driver.findElement(By.id("years")));

        days.selectByValue("1");
        months.selectByValue("1");
        years.selectByValue("2000");

        driver.findElement(By.id("first_name")).sendKeys("Ahmad");
        driver.findElement(By.id("last_name")).sendKeys("Tester");
        driver.findElement(By.id("company")).sendKeys("TestCompany");
        driver.findElement(By.id("address1")).sendKeys("Amman Street 123");
        driver.findElement(By.id("address2")).sendKeys("Building 5");

        Select country = new Select(driver.findElement(By.id("country")));
        country.selectByVisibleText("Canada"); 

        driver.findElement(By.id("state")).sendKeys("Amman");
        driver.findElement(By.id("city")).sendKeys("Amman");
        driver.findElement(By.id("zipcode")).sendKeys("11118");
        driver.findElement(By.id("mobile_number")).sendKeys("0790000000");

        driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();

        Thread.sleep(2000);
        driver.findElement(By.xpath("//a[@data-qa='continue-button']")).click();

        Thread.sleep(2000); 
    }

    private void doLogin(String email, String password) throws InterruptedException {

        driver.navigate().to(loginURL);

        driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys(email);
        driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys(password);
        driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

        Thread.sleep(2000);
    }

    private void doLogout() throws InterruptedException {
        WebElement logoutLink = driver.findElement(By.xpath("//a[normalize-space()='Logout']"));
        logoutLink.click();
        Thread.sleep(2000);
    }

    @Test
    public void signup_and_login_three_times() throws InterruptedException {

        String password = "Dania123!";

        for (int i = 0; i < 3; i++) {

            System.out.println("====== ROUND " + (i + 1) + " ======");

            String email = generateRandomEmail();
            System.out.println("Using email: " + email);

            doSignup(email, password);

            doLogout();

            doLogin(email, password);

            doLogout();
        }
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}
