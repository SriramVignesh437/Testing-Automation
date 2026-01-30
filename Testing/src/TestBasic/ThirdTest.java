package TestBasic;

import org.testng.annotations.*;

public class ThirdTest {

	@BeforeGroups("Case1")
	  public void beforecase1() {
		System.out.println("----beforeCase1------");
	  }
	@AfterGroups("Case1")
	  public void aftercase1() {
		System.out.println("----AfterCase1------");
	  }
	@Test(groups = {"Case1"})
	  public void f1() {
		System.out.println("----excecute 1------");
		
	  }
	@Test(groups = {"Case1"}, enabled = false)
	  public void f2() {
		System.out.println("----excecute 2------");
	  }
	@Test(groups = {"Case2"})
	  public void f3() {
		System.out.println("----excecute case2 1------");
	  }
	@BeforeGroups("Case2")
	  public void beforecase2() {
		System.out.println("----beforeCase2------");
	  }
	@Test(groups = {"Case2"},enabled = false)
	  public void f8() {
		System.out.println("----excecute case2 2------");
	  }
	@AfterGroups("Case2")
	  public void aftercase2() {
		System.out.println("----AfterCase2------");
	  }
	@Test(dependsOnGroups = {"Case1"})
	  public void f5() {
		  System.out.println("--this will be executed if all Case 1's are excecuted-");
	  }
}
