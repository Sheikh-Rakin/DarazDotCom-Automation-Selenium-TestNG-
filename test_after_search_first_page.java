package TaskLists;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class test_after_search_first_page extends Base{
	
	@Test(priority=1)
	public void testSearchResultForFirstPage() {
		//search 'hp laptop core i5' in search box and click search button
		sendKeys(By.xpath("//input[@id = 'q']"), "hp laptop core i5");
		click(By.xpath("//a[@class='search-box__button--1oH7']"));
		
		List<WebElement> itemList = driver.findElements(By.xpath("//div[@data-qa-locator='product-item']"));
		System.out.println("I first page search items: " + itemList.size());
		Assert.assertEquals(itemList.size(), 40);
	}
	
	@Test(priority=2)
	public void TotalSearchResultLowToHigh() {
		sendKeys(By.xpath("//input[@id = 'q']"), "hp laptop core i5");
		click(By.xpath("//a[@class='search-box__button--1oH7']"));
		
		click(By.xpath("//div[text()='Best Match']"));
		click(By.xpath("//div[text()='Price low to high']"));
		
		List<WebElement> itemList = driver.findElements(By.xpath("//div[@data-qa-locator='product-item']"));
		System.out.println("Total Item Low to High in one Page: " + itemList.size());
		Assert.assertEquals(itemList.size(), 40);
	}
	
	@Test(priority=3)
	public void TotalSearchResultHighToLow() {
		sendKeys(By.xpath("//input[@id = 'q']"), "hp laptop core i5");
		click(By.xpath("//a[@class='search-box__button--1oH7']"));
		
		click(By.xpath("//div[text()='Best Match']"));
		click(By.xpath("//div[text()='Price high to low']"));
		
		List<WebElement> itemList = driver.findElements(By.xpath("//div[@data-qa-locator='product-item']"));
		System.out.println("Total Item High To Low in one Page: " + itemList.size());
		Assert.assertEquals(itemList.size(), 40);
	}
	
	@Test(priority=4)
	public void TotalSearchResultBestMatch() {
		sendKeys(By.xpath("//input[@id = 'q']"), "hp laptop core i5");
		click(By.xpath("//a[@class='search-box__button--1oH7']"));
		
		click(By.xpath("//div[text()='Best Match']"));
		click(By.xpath("//div[text()='Price high to low']"));
		
		List<WebElement> itemList = driver.findElements(By.xpath("//div[@data-qa-locator='product-item']"));
		System.out.println("Total Item Best Match in one Page: " + itemList.size());
		Assert.assertEquals(itemList.size(), 40);
	}
	
	@Test(priority=5)
	public void typesOfServices() {
		sendKeys(By.xpath("//input[@id = 'q']"), "hp laptop core i5");
		click(By.xpath("//a[@class='search-box__button--1oH7']"));
		
		List<WebElement> serviceList = driver.findElements(By.xpath("//div[@class='SEBPs']/div[3]/div[2]/div/div/label"));
		System.out.println("Types of service size: " + serviceList.size());
		Assert.assertEquals(serviceList.size(), 8);
		
		int count = 1;
		for(WebElement service : serviceList) {
			String serviceName = service.findElement(By.xpath(".//span[2]")).getText();
			
//			boolean displayed = service.findElement(By.xpath(".//span[2]")).isDisplayed();
//			boolean enabled = service.findElement(By.xpath(".//span[2]")).isEnabled();
//			boolean selected = service.findElement(By.xpath(".//span[2]")).isSelected();
//			Assert.assertEquals(serviceName, true);
			
			System.out.println("service Name ["+ count +"] : " + serviceName);
			count++;
			
			if (serviceName == "Mall") {
				Assert.assertEquals(serviceName, "Mall");
			}
			else if (serviceName == "Flash Sale") {
				Assert.assertEquals(serviceName, "Flash Sale");
			}
			else if (serviceName == "Free Delivery") {
				Assert.assertEquals(serviceName, "Free Delivery");
			}
			else if (serviceName == "PayDay") {
				Assert.assertEquals(serviceName, "PayDay");
			}
			else if (serviceName == "Voucher Max") {
				Assert.assertEquals(serviceName, "Voucher Max");
			}
			else if (serviceName == "Choice") {
				Assert.assertEquals(serviceName, "Choice");
			}
			else if (serviceName == "Best Price Guaranteed") {
				Assert.assertEquals(serviceName, "Best Price Guaranteed");
			}
			else if (serviceName == "Coins") {
				Assert.assertEquals(serviceName, "Coins");
			}
		}
	}
	
	@Test(priority=6)
	public void typesOfWarrenty() {
		sendKeys(By.xpath("//input[@id = 'q']"), "hp laptop core i5");
		click(By.xpath("//a[@class='search-box__button--1oH7']"));
		
		List<WebElement> warrentyList = driver.findElements(By.xpath("//div[@class='SEBPs']/div[7]/div[2]/div/div/label"));
		System.out.println("Types of Warrenty size: " + warrentyList.size());
		Assert.assertEquals(warrentyList.size(), 6);
		
		int count = 1;
		for(WebElement warrenty : warrentyList) {
			String warrentyName = warrenty.findElement(By.xpath(".//span[2]")).getText();
			
//			boolean displayed = service.findElement(By.xpath(".//span[2]")).isDisplayed();
//			boolean enabled = service.findElement(By.xpath(".//span[2]")).isEnabled();
//			boolean selected = service.findElement(By.xpath(".//span[2]")).isSelected();
//			Assert.assertEquals(serviceName, true);
			
			System.out.println("Warrenty Type Name ["+ count +"] : " + warrentyName);
			count++;
			
			if (warrentyName == "No Warranty") {
				Assert.assertEquals(warrentyName, "No Warranty");
			}
			else if (warrentyName == "Brand Warranty") {
				Assert.assertEquals(warrentyName, "Brand Warranty");
			}
			else if (warrentyName == "Seller Warranty") {
				Assert.assertEquals(warrentyName, "Seller Warranty");
			}
			else if (warrentyName == "International Manufacturer Warranty") {
				Assert.assertEquals(warrentyName, "International Manufacturer Warranty");
			}
			else if (warrentyName == "Local seller warranty") {
				Assert.assertEquals(warrentyName, "Local seller warranty");
			}
			else if (warrentyName == "Non-local warranty") {
				Assert.assertEquals(warrentyName, "Non-local warranty");
			}
		}
	}

}
