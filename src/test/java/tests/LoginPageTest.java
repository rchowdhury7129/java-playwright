package tests;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import pages.BaseClass;
import pages.LoginPage;

public class LoginPageTest extends BaseClass {

    @BeforeMethod
    public void runBeforeEachTestMethod(){
        setUp();
        openUrl("https://bestbuy.com/");
    }

    @Test (groups = "smoke", description = "This test click create an account and fills the form")
    public void createAccountTest() throws InterruptedException{
        LoginPage loginPage = new LoginPage(page);
        loginPage.createAnAcc();
    }

    @Test (groups = "smoke", description = "This test clicks through the dropdown menu")
    public void dropDownTest() throws InterruptedException{
        LoginPage loginPage = new LoginPage(page);
        loginPage.dropDowns();
    }

    @AfterMethod
    public void closeBrowser(ITestResult result) {
        tearDown(result);
    }
}
