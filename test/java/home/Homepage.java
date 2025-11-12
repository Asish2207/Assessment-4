package home;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Homepage {
    WebDriver driver;
    WebDriverWait wait;

    public Homepage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    
    public void Category() {
        WebElement laptopsLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Laptops"))
        );
        laptopsLink.click();
        System.out.println("✅ Clicked on Laptops category");
    }

 
    public void srchpdt() {
        WebElement product = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Sony vaio i5"))
        );
        product.click();
     
    }

    public void selectProduct() {
      
        WebElement addCartBtn = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//button[text()='Add to cart' or normalize-space()='Add to cart']")
            )
        );
        addCartBtn.click();
      


        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        
    }

   
    public void viewCart() {
        WebElement cartLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Cart"))
        );
        cartLink.click();
        
    }


		// TODO Auto-generated method stub
		
	}


