package OrangeHRM;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class LeaveModuleTest extends BaseTest 
{

    @Test
    public void leaveModule() throws InterruptedException 
    {
        login();

        driver.findElement(By.xpath("//span[text()='Leave']")).click();
        Thread.sleep(2000);
    }
}

