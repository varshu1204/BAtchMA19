package Practice;

import org.testng.annotations.Test;

public class Demo1Test {

	
	@Test(groups = "smoke")
	public void HPTest()
	{
		System.out.println("Harry");
		System.out.println("Ron");
		System.out.println("Ginny");
	}
	
	
}
