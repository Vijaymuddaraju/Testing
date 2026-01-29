package day7.findelementsmethod;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsMethod {

	public static void main(String[] args) {
	
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		
		// FindElements method to fetch all the elements inside the section
		
		/*
		 * List<WebElement> options = driver.findElements(By.id("multiselect1"));
		 * 
		 * for(WebElement option : options) { System.out.println(option.getText());
		 * 
		 * }
		 * 
		 */
		
		List<WebElement> lists = driver.findElements(By.xpath("//div[@id='HTML26']//div[@class='widget-content']/ul/li"));
		
		for(WebElement list : lists)
		{
			System.out.println(list.getText());
		}
		
		driver.quit();
	}

}
