package day7.findelementsmethod;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindowNewTab {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		
		String omayowindow = driver.getWindowHandle();// omayo windowID
		
		WebElement textbox = driver.findElement(By.id("ta1"));
		textbox.sendKeys("Hello World!");
		
		Thread.sleep(3000);
		
		// Switching to a new Tab
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://tutorialsninja.com/demo/");
		
		Thread.sleep(3000);
		
		WebElement searchboxfield = driver.findElement(By.name("search"));
		searchboxfield.sendKeys("Macbook");
		
		Thread.sleep(3000);
		
		WebElement searchbtn = driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']"));
        searchbtn.click();
        
        Thread.sleep(3000);
        
        driver.switchTo().window(omayowindow);
        WebElement malebtn = driver.findElement(By.xpath("//input[@id='radio1']"));
        malebtn.click();
        
        Thread.sleep(3000);
        
        driver.quit();
	}

}
