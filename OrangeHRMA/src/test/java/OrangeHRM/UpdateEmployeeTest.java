package OrangeHRM;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class UpdateEmployeeTest extends BaseTest
{
    @Test
    public void updateEmployee() throws InterruptedException 
    {
        login();

        driver.findElement(By.xpath("//span[text()='PIM']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("Rohan");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("(//div[@class='oxd-table-card'])[1]")).click();
        Thread.sleep(2000);

        driver.findElement(By.name("lastName")).clear();
        driver.findElement(By.name("lastName")).sendKeys("UserUpdated");

        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
}
