package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Loginclass;

public class Logintest extends Baseclass{
	
	@Test
	public void testLogin() 
	{
	Loginclass ob=new Loginclass(driver);
	ob.setValue("standard_user", "secret_sauce");
	ob.login();
	ob.titleVrfy();
	ob.urlVrfy();
	}
	

}
