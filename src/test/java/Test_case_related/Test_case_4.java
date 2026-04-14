package Test_case_related;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import AllWebpagerelated_Class.All_shoes_page;

import Utilities_pkg.Base_class;
import Utilities_pkg.Lister_logic;
import Utilities_pkg.Rtry_logic;
@Listeners(Lister_logic.class)
public class Test_case_4 extends Base_class {
	
	@Test(retryAnalyzer = Rtry_logic.class)
	public void useridandclcikonsignCTA3() throws Exception {
		
		All_shoes_page f1=new All_shoes_page(driver);
		Reporter.log("mouse hover on sign is option");
		f1.moushover();
		Reporter.log("click on sign in option");
		f1.clikonwe();
		Reporter.log("insrt the value in pass");
		f1.insertthevalue();
		
		f1.clickonl();
		f1.passwordfield();
		f1.clickonsignCTA();
		f1.search2();
		Reporter.log("clicked 2nd shoes the value in pass");
		f1.clickonfirstproduct();
	}
}




