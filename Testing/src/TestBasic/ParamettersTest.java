package TestBasic;

import org.testng.annotations.*;

public class ParamettersTest {
  @Test
  @Parameters({"Name"})
  public void f(String Name) {
	  System.out.println(Name);
  }
  
  @Test(dataProvider = "numbers")
  public void dataProvider(int a , int b,int c) {
	  System.out.println("SUm "+a+" = "+ (c+b));
  }
  @DataProvider(name="numbers")
  public Object[][] getData(){
	  return new Object[][] {
		  {1,4,5},{2,3,7}
	  };
  }
}
