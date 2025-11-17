package OrangeHRM;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest
{
    @Test
    public void logoutTest() throws InterruptedException 
    {
        login();

        driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//a[text()='Logout']")).click();
    }
}
