package OrangeHRM;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class AddEmployeeTest extends BaseTest
{
    @Test
    public void addEmployee() throws InterruptedException 
    {
        login();   

        driver.findElement(By.xpath("//span[text()='PIM']")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("//a[text()='Add Employee']")).click();
        Thread.sleep(2000);

        driver.findElement(By.name("firstName")).sendKeys("Rohan");
        Thread.sleep(2000);
        driver.findElement(By.name("lastName")).sendKeys("kadam");
        Thread.sleep(2000);

        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
}
