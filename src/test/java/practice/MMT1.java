package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class MMT1 {

	@Test
	public void verifyAllTextOfNavigation() {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.cssSelector(".commonModal__close")).click();
		String[] menuTabs = {
			    "Flight",
			    "Hotels",
			    "Homestays & Villas",
			    "Holiday Packages",
			    "Trains",
			    "Buses",
			    "Cabs",
			    "Tours & Attractions",
			    "Visa",
			    "Cruise",
			    "Forex Card & Currency",
			    "Travel Insurance"
			};

		List<WebElement> allText = driver.findElements(By.cssSelector(".headerIconTextAlignment.chNavText.darkGreyText"));
		SoftAssert soft=new SoftAssert();
		for(int i=0;i<menuTabs.length;i++) {
			String actual=allText.get(i).getText().trim();
			String expected=menuTabs[i];
			//System.out.println("Actual: " + actual + " | Expected: " + expected);
			soft.assertEquals(actual, expected,"Mismatch at index "+i);
		}
		soft.assertAll();
		driver.close();
	}
	
	
	
}
