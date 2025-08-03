package TaskLists;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class testSearchFirstPage extends Base{
	@Test(priority=1)
	public void testSearchresults() {
		//search 'hp laptop core i5' in search box and click search button
		driver.findElement(By.id("q")).sendKeys("hp laptop core i5");
		driver.findElement(By.xpath("//a[@class='search-box__button--1oH7']")).click();
		
		//total result
		String totalResult = driver.findElement(By.xpath("//div[@class=' M4pDu']")).getText();
		System.out.println("Total Search Result :" + totalResult);
		
		Assert.assertEquals(totalResult, "3019 items found for \"hp laptop core i5\"");
	}
	
	@Test (priority=2)
	public void testSearchResultForFirstPage() {
		//search 'hp laptop core i5' in search box and click search button
		driver.findElement(By.id("q")).sendKeys("hp laptop core i5");
		driver.findElement(By.xpath("//a[@class='search-box__button--1oH7']")).click();
		
		List<WebElement> itemList = driver.findElements(By.xpath("//div[@data-qa-locator='product-item']"));
		System.out.println("I first page search items: " + itemList.size());
		Assert.assertEquals(itemList.size(), 40);
	}
	
}

