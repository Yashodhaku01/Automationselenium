package Testng;

import org.testng.annotations.Test;

public class testngGroups {
	
	@Test(enabled=true, groups={"smoke"})
	public void login1() {
		System.out.println("smoke group");	}



    @Test(enabled=true, groups={"regression"})
    public void login2() {
	System.out.println("regression group");	}
    
    @Test(enabled=true, groups={"smoke","regression"})
    public void login3() {
	System.out.println("smoke and regression group");	}


}
