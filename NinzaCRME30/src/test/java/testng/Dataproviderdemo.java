package testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataproviderdemo {
	@DataProvider
	public Object[][] logindetails() {

		Object[][] obj = new Object[3][2];
		obj[0][0] = "rashmi";
		obj[0][1] = "rashmi123";

		obj[1][0] = "sandip";
		obj[1][1] = "sandip123";

		obj[2][0] = "guna";
		obj[2][1] = "guna123";

		return obj;
	}

	@Test(dataProvider = "logindetails")
	public void login(String username, String password) {
		System.out.println(username + "===" + password);
	}
}
