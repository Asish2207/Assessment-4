package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Loginpage {
    WebDriver driver;

    public Loginpage(WebDriver driver) {
        this.driver=driver;
    }
    public void login() {
        WebElement lg=driver.findElement(By.linkText("Log in"));
        lg.click();
    }

    public void setUser(String uname) {
        WebElement user=driver.findElement(By.id("loginusername"));
        user.clear();
        user.sendKeys(uname);
    }
    public void setPass(String pass) {
        WebElement passwd=driver.findElement(By.id("loginpassword"));
        passwd.clear();
        passwd.sendKeys(pass);
    }
     public void loginClk() {
          WebElement lgck=driver.findElement((By.xpath("//button[@type='button' and @onclick='logIn()' and text()='Log in']")));
          lgck.click();
     }
    public WebElement verifyLogout() {
        WebElement ltext=driver.findElement(By.id("logout2"));
        return ltext;
    }
}
