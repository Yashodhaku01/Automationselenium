package Testng;

import org.testng.annotations.Test;

public class innvocationcount {
	
	@Test(invocationCount=10)
	public void count() {
		System.out.println("method will be executed 10 times");
	}

}
