package TestCase;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Login.Loginpage;
import TestBase.Base;
import home.Homepage;

public class TestCases extends Base{
	
	Loginpage obj;
	Homepage hobj;
	@BeforeClass
	
	public void objinit() {
		obj=new Loginpage(driver);
		hobj=new Homepage(driver);
	}
	 @Test
	public void tc001() throws InterruptedException {
		  obj.login();
		    obj.setUser("Asish");
		    obj.setPass("asish1234");
		    obj.loginClk();
		    Thread.sleep(2000);
	 }
	 @Test
	 public void tc002() throws InterruptedException {
	     hobj.Category();
	     hobj.srchpdt();
	     hobj.selectProduct();
	     hobj.addCart();
	     hobj.viewCart();
	     Thread.sleep(2000);
	 }
}

