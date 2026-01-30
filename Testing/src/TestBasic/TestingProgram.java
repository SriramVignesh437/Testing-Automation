package TestBasic;

import org.testng.annotations.Test;

public class TestingProgram {
	@Test(enabled = false)//will disable the test case
	public void display(){
		System.out.println("Hello");
	}
	
	
}
;