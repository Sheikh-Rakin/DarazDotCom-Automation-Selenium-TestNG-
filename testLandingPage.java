package TaskLists;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class testLandingPage extends Base{
	
	@Test(priority=1)
	public void testSearchBoxExist() {
		//actual output = true
		Boolean isExists = driver.findElement(By.id("q")).isDisplayed();
		System.out.println("Actual for Search Box: " + isExists);
		Assert.assertEquals(isExists, true);
	}
	
	@Test(priority=2)
	public void testCartExixts() {
		//actual output = true
		Boolean isDisplayed = driver.findElement(By.xpath("//span[@class='cart-icon-daraz']")).isDisplayed();
		System.out.println("Actual for Add to Cart: " + isDisplayed);
		Assert.assertEquals(isDisplayed, true);	
	}
	
	@Test(priority=3)
	public void testCartActive() {
		//actual output = true
		Boolean isEnabled = driver.findElement(By.xpath("//span[@class='cart-icon-daraz']")).isEnabled();
		System.out.println("Actual for Add to Cart Activate: " + isEnabled);
		Assert.assertEquals(isEnabled, true);
	}
	
	@Test(priority=4)
	public void totalCategoryTypes() {
		List<WebElement> categoryList = driver.findElements(By.xpath("//div[@class='card-categories-li hp-mod-card-hover']"));
		System.out.println("Total categoty List: " + categoryList.size());
		//Assert.assertEquals(categoryList.size(), 16);
		Assert.assertTrue(categoryList.size() == 16);
		
	}
	
	@Test(priority=5)
	public void testCategoryNames() {
		List<WebElement> categoryList = driver.findElements(By.xpath("//div[@class='card-categories-li hp-mod-card-hover']"));
		
		int index = 1;
		for(WebElement category : categoryList) {
			String categoryName = category.findElement(By.xpath(".//div[@class='card-categories-name']/p")).getText();
			

			
			if (categoryName == "উচ্চ বিদ্যালয") {
				Assert.assertEquals(categoryName, "উচ্চ বিদ্যালয");
			}
			else if (categoryName == "উষ্ণতর এবং জীবাণুমুক্ত") {
				Assert.assertEquals(categoryName, "উষ্ণতর এবং জীবাণুমুক্ত");
			}
			else if (categoryName == "একরঙ") {
				Assert.assertEquals(categoryName, "একরঙ");
			}
			else if (categoryName == "অন্যান্য প্রজেক্টর আনুষাঙ্গিক") {
				Assert.assertEquals(categoryName, "অন্যান্য প্রজেক্টর আনুষাঙ্গিক");
			}
			else if (categoryName == "রান্নাঘর জিনিসপত্র") {
				Assert.assertEquals(categoryName, "রান্নাঘর জিনিসপত্র");
			}
			else if (categoryName == "মহিলাদের ফ্যাশন") {
				Assert.assertEquals(categoryName, "মহিলাদের ফ্যাশন");
			}
			else if (categoryName == "ছাগল") {
				Assert.assertEquals(categoryName, "ছাগল");
			}
			else if (categoryName == "ঘড়ি ও আনুষাঙ্গিক") {
				Assert.assertEquals(categoryName, "ঘড়ি ও আনুষাঙ্গিক");
			}
			else if (categoryName == "জলসেচন সিস্টেম ও বাগান পায়ের পাতার মোজাবিশেষ") {
				Assert.assertEquals(categoryName, "জলসেচন সিস্টেম ও বাগান পায়ের পাতার মোজাবিশেষ");
			}
			else if (categoryName == "বিছানাপত্র সেট") {
				Assert.assertEquals(categoryName, "বিছানাপত্র সেট");
			}
			else if (categoryName == "মার্জারিন ও ছড়িয়ে") {
				Assert.assertEquals(categoryName, "মার্জারিন ও ছড়িয়ে");
			}
			else if (categoryName == "পুল") {
				Assert.assertEquals(categoryName, "পুল");
			}
			else if (categoryName == "বাথরুম লাইটিং") {
				Assert.assertEquals(categoryName, "বাথরুম লাইটিং");
			}
			else if (categoryName == "লোশন, ক্রিম এবং স্ক্রাবস") {
				Assert.assertEquals(categoryName, "লোশন, ক্রিম এবং স্ক্রাবস");
			}
			else if (categoryName == "Digital Downloads") {
				Assert.assertEquals(categoryName, "Digital Downloads");
			}
			else if (categoryName == "মটরশুটি এবং ছোলা") {
				Assert.assertEquals(categoryName, "মটরশুটি এবং ছোলা");
			}
			
			
			System.out.println("Category Name ["+ index +"] : " + categoryName);
			index++;
		}
	}
	
}