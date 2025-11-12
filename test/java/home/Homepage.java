package home;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Homepage {
	WebDriver driver;
	
	public Homepage(WebDriver driver) {
		this.driver=driver;
	}
	 public void Category() throws InterruptedException {
	        WebElement elment = driver.findElement(By.linkText("Laptops"));

	        elment.click();
	        Thread.sleep(2000);
	    }
	    public void srchpdt() {
	        WebElement pdt=driver.findElement(By.linkText("Laptops"));
	        pdt.click();
	    }
	    public void selectProduct() {
	        WebElement laptop=driver.findElement(By.linkText("Sony vaio i5"));
	        laptop.click();
	    }
	    public void addCart() throws InterruptedException {
	        WebElement addcart=driver.findElement(By.linkText("Add to cart"));
	        addcart.click();
	        Thread.sleep(2000);
	        driver.switchTo().alert().accept();
	    }
	    public void viewCart() {
	        WebElement crt=driver.findElement(By.linkText("Cart"));
	        crt.click();
	    }

	}
		
