package Test_case_related;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


import AllWebpagerelated_Class.Search_page;
import Utilities_pkg.Base_class;
import Utilities_pkg.Lister_logic;
import Utilities_pkg.Rtry_logic;
@Listeners(Lister_logic.class)
public class Test_case_3 extends Base_class {

	@Test(retryAnalyzer = Rtry_logic.class)
	public void useridandclcikonsignCTA3() {
		
		Search_page f=new Search_page(driver);
		
		f.moushover(driver);
		f.clikonwe();
		
		f.insertthevalue();
		f.clickonl();
		f.passwordfield();
		f.clickonsignCTA();
		f.search2();
	}
}

