package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Loginclass {
	WebDriver driver;
	String url="https://www.saucedemo.com/";
	String nextUrl="https://www.saucedemo.com/inventory.html";
	
	@FindBy(id="user-name")
	WebElement userName;
	@FindBy(id="password")
	WebElement passWord;
	@FindBy(id="login-button")
	WebElement loginBtn;
	
	public Loginclass(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void titleVrfy()
	{
		String actTtle=driver.getTitle();
		String expTtle="Swag Labs";
		Assert.assertEquals(expTtle, actTtle);
	}
	
	public void setValue(String name,String pass)
	{
		userName.sendKeys(name);
		passWord.sendKeys(pass);
	}
	
	public void login()
	{
		loginBtn.click();
	}
	public void urlVrfy()
	{
		driver.get(nextUrl);
		Assert.assertEquals(driver.getCurrentUrl(),nextUrl,"Next page did not open after login");
	}
	

}
