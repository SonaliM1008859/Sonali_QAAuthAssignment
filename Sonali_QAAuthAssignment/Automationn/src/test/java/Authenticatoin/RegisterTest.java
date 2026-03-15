package Authenticatoin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterTest {
	public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("http://localhost:3000/register");

        driver.findElement(By.id("")).sendKeys("SonaliTest");
        driver.findElement(By.id("")).sendKeys("sonali1@test.com");
        driver.findElement(By.id("")).sendKeys("Test123456789");
        driver.findElement(By.id("")).sendKeys("Test123456789");
        driver.findElement(By.id("")).click();

        driver.quit();
    }

}
