package Udemy_package_01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators_01 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		
		driver.get("http://spicejet.com");
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		//driver.findElement(By.xpath("//input[@value=\"Agra (AGR)\"]")).click();
		driver.findElement(By.xpath("//div[@data-testid='to-testID-origin']//input[@type='text']")).sendKeys("Agra");
		//driver.quit();

				
	}//circle[@cx='9' and @r='8' and @fill='#FFF' and @stroke='#DDDDDD']


}
