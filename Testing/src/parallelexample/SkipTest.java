package parallelexample;

import org.testng.annotations.Test;
import org.testng.SkipException;

public class SkipTest {
	boolean flag = true;
  @Test
  public void f() {
	  if(flag)
		  throw new SkipException(" ERROR");
	  System.out.print("Skip Exception");
  }
}
