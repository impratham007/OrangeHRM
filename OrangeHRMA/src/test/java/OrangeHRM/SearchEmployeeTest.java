package OrangeHRM;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class SearchEmployeeTest extends BaseTest
{
    @Test
    public void searchEmployee() throws InterruptedException 
    {
        login();

        driver.findElement(By.xpath("//span[text()='PIM']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("Rohan");
        Thread.sleep(2000);

        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
}
