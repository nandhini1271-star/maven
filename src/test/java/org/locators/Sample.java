package org.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sample {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://checkout.profitroom.com/en/booking/step3/fabric/thecapetonianhotel/CPTZHGM/76f69dbdd94b49faa3bcd89c1895cd03?cart_id=3f71ce76-b2ce-4804-8962-2b8932dfb37c&OfferID=767707&occupancy=3749521@1&rooms=426527&Currency=ZAR&checkin=2026-01-25&checkout=2026-01-26&firstStepOccupancy[r1_adults]=2");
		
		Thread.sleep(3000);
		WebElement name = driver.findElement(By.xpath("//*[@id=\"bookerName\"]"));
		
		driver.findElement(By.xpath("//button[text()='Reject']")).click();
		driver.findElement(By.id("bookerName")).sendKeys("Smartskills k");
		
	}
}
