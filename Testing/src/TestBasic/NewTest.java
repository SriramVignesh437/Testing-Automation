package TestBasic;


import org.testng.annotations.*;

public class NewTest {
 
  @AfterClass
  public void afterClass() {
	  System.out.println("----   afterClass  ------");
  }
  @BeforeClass
  public void BeforeClass() {
	  System.out.println("----   BeforeClass   ------");
  }
  
  @Test(description = "My first test case")
  public void f1() {
	  System.out.println("----Test Case 1------");
  }
  @BeforeGroups("CASE1")
  public void grp() {
	  
  }
  @Test(groups = {"CASE1"})
  public void f3() {
	  System.out.println("----Test Case 3------");
  }
  @Test(timeOut = 100)//in 200ms
  public void f2() throws InterruptedException {
	  Thread.sleep(200);
	  System.out.println("----Test Case 2------");
  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("---- beforeMethod ------");
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("---- afterMethod ------");
  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("==== beforeTest ------");
  }

  @AfterTest
  public void afterTest() {
	  System.out.println("==== afterTest ------");
  }

}
