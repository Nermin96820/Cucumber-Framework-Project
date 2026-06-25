
package Utils;

import Pages.AddEmployeePage;
import Pages.LoginPage;

public class PageInitialiser {

    public static AddEmployeePage addEmployeePage;
    public static LoginPage loginPage;



    public static void initializePageObjects(){
        addEmployeePage = new AddEmployeePage();
        loginPage = new LoginPage();
    }



}
