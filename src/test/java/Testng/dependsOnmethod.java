package Testng;

import org.testng.annotations.Test;

public class dependsOnmethod {
	
	@Test
	public void login() {
		System.out.println("login");
	}
	
	@Test(dependsOnMethods="login")
	public void home() {
		System.out.println("homepage");
	}

}
