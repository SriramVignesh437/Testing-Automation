package TestBasic;

import org.testng.annotations.Test;

public class FourthTest {
  @Test(priority = 1)
  public void f1() {
	  System.out.println("----Priority 1 ------");
  }
  @Test
  public void f2() {
	  System.out.println("----Priority ------");
  }
  @Test(priority = 2)
  public void f3() {
	  System.out.println("----Priority 2 ------");
  }
  @Test(enabled = true)
  public void f4() {
	  System.out.println("--- ---executed---");
  }
  @Test(dependsOnMethods = {"f4"})
  public void f5() {
	  System.out.println("--this will be executed if f4 is excecuted-");
  }
  @Test
  public void f6() {
  }
}
