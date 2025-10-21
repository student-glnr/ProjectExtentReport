package extentreport;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SampleClass {
public static WebDriver driver;
	
	
	@Test(priority=1)
    public void OpenBrowser() {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	System.out.println("Open chrome browser");
	driver.get("https://www.facebook.com/");
    }
	
	@Test(priority=2,dependsOnMethods= {"OpenBrowser"})
    public void EnterMailNPass() {
	driver.findElement(By.xpath("//input[@id='email']")).sendKeys("Arjun81");
	driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("arjun81@gmail.com");

    }
	@Test(priority=3,dependsOnMethods= {"EnterMailNPass"})
    public void ClickSubmit() {
	driver.findElement(By.xpath("//button[@value='1']")).click();
	
	
    }
}
