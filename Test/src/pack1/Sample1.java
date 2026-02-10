package pack1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
ChromeDriver driver=new ChromeDriver();
JavascriptExecutor js = (JavascriptExecutor) driver;
driver.get("https://morent-car.archisacademy.com/");
Thread.sleep(1000);
driver.manage().window().maximize();
Thread.sleep(1000);
driver.navigate().refresh();
Thread.sleep(1000);
System.out.println(driver.getTitle());
WebElement btn=driver.findElement(By.xpath("//*[@id=\"root\"]/header/div[3]/div/div/div[2]"));
btn.click();
Thread.sleep(3000);
//WebElement txtfld1=driver.findElement(By.name("identifier"));
WebElement txtfld1=driver.findElement(By.xpath("//*[@id=\"identifier-field\"]"));
txtfld1.sendKeys("doe+clerk_test@example.com");
Thread.sleep(1000);
driver.findElement(By.xpath("//*[@id=\"__next\"]/div/div/div/div/div[1]/div[2]/form/div[2]/button")).click();
Thread.sleep(1000);
driver.findElement(By.xpath("//*[@id=\"password-field\"]")).sendKeys("morenttest@12345");
Thread.sleep(1000);
driver.findElement(By.xpath("//*[@id=\"__next\"]/div/div/div/div/div[1]/div[2]/form/button[2]")).click();
Thread.sleep(1000);
WebElement otp=driver.findElement(By.xpath("//*[@id=\"__next\"]/div/div/div/div/div[1]/div[2]/div[1]/div/div[1]/div/div[2]/input"));
otp.sendKeys("424242");
Thread.sleep(3000);
js.executeScript("window.scrollBy(0,8000)");
driver.findElement(By.xpath("//*[@id=\"root\"]/main/div[2]/div[2]/div[1]/div[7]/div[4]")).click();
js.executeScript("window.scrollBy(0,-8000)");
driver.findElement(By.xpath("//*[@id=\"root\"]/header/div[3]/div/div/a[1]/button")).click();
}
}