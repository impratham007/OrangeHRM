package OrangeHRM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest 
{
	 public WebDriver driver;

	    @BeforeMethod
	    public void setup() 
	    {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    }

	    public void login() throws InterruptedException 
	    {
	        driver.findElement(By.name("username")).sendKeys("Admin");
	        Thread.sleep(2000);
	        driver.findElement(By.name("password")).sendKeys("admin123");
	        Thread.sleep(2000);
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	    }

	    @AfterMethod
	    public void tearDown() throws InterruptedException 
	    {
	        Thread.sleep(2000);
	        driver.quit();
	    }     	        

}
