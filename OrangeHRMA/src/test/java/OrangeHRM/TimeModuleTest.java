package OrangeHRM;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TimeModuleTest extends BaseTest 
{

    @Test
    public void timeModule() throws InterruptedException 
    {
        login();

        driver.findElement(By.xpath("//span[text()='Time']")).click();
        Thread.sleep(1000);
    }
}
