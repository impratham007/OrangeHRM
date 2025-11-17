package OrangeHRM;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class AdminUserMgmtTest extends BaseTest
{
    @Test
    public void adminUserManagement() throws InterruptedException 
    {
        login();

        driver.findElement(By.xpath("//span[text()='Admin']")).click();
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//label[text()='Username']/parent::div/following-sibling::div//input"))
              .sendKeys("Admin");

        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
}
