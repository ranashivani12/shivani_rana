package Login.page;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {

    public static void main(String[] args) throws InterruptedException {

        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        //user name
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("standard_user");

        //password
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("secret_sauce");

        //click login page
        driver.findElement(By.xpath("//input[@type='submit']")).click();
        Thread.sleep(4000);
          // sort
        driver.findElement(By.xpath("//select[@class='product_sort_container']")).click();
        driver.findElement(By.xpath("//option[@value='hilo']")).click();
        Thread.sleep(2000);
        //after sort by add items
        driver.findElement(By.xpath("(//div[@class='inventory_item_description']/..//button)[1]")).click();
        driver.findElement(By.xpath("(//div[@class='inventory_item_description']/..//button)[2]")).click();

        driver.findElement(By.xpath("(//div[@class='inventory_item_description']/..//button)[6]")).click();

        //opne the bag
        Thread.sleep(1000);

        driver.findElement(By.xpath("//span[@class='shopping_cart_badge']")).click();
        //click on the checkout button
        driver.findElement(By.xpath("//button[@id='checkout']")).click();
        Thread.sleep(3000);

        driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("abc");
        driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("pass");
        driver.findElement(By.xpath("//input[@placeholder='Zip/Postal Code']")).sendKeys("765");
        driver.findElement(By.xpath("//input[@type='submit']")).click();
        Thread.sleep(3000);

        //finish button
        driver.findElement(By.xpath("//button[@id='finish']")).click();

        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@id='back-to-products']")).click();

    }
}
