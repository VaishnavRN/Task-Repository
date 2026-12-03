package pagepkg;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class InventoryClass {
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement title;
	
	@FindBy(id="add-to-cart-sauce-labs-backpack")
	WebElement addCart;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement cartBtn;
	
	public void headlineVrfy()
	{
		String headLine="Products";
		Assert.assertEquals(title, headLine);
	}
	
	public void addCartMthd()
	{
		addCart.click();
	}
	
	public void cart()
	{
		cartBtn.click();
	}

}
