package Authenticatoin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
	public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("http://localhost:3000/login");

        driver.findElement(By.id("")).sendKeys("sonali1@test.com");
        driver.findElement(By.id("")).sendKeys("Test123456789");
        driver.findElement(By.id("")).click();

        driver.quit();
    }

}
