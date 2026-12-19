package tests;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import pages.BaseClass;
import pages.DemoQaHomePage;

public class DemoQaHomePageTest extends BaseClass {

    @BeforeMethod
    public void runBeforeEachTestMethod(){
        setUp();
        openUrl("https://demoqa.com/");
    }

    @Test (groups = "smoke", description = "This test checks the visibility of site logo")
    public void logoVisibilityCheckTest() throws InterruptedException{
        DemoQaHomePage demoQaHomePage = new DemoQaHomePage(page);
        demoQaHomePage.siteLogoVisibilityCheck();
    }

    @Test (groups = "smoke", description = "This test gets all links and stores it in an array")
    public void getAllTheLinksTest() throws InterruptedException{
        DemoQaHomePage demoQaHomePage = new DemoQaHomePage(page);
        demoQaHomePage.getAllTheLinks();
    }

    @Test (groups = "smoke", description = "This test clicks on the banner link opening a new page")
    public void clickOnBannerLinkTest() throws InterruptedException{
        DemoQaHomePage demoQaHomePage = new DemoQaHomePage(page);
        demoQaHomePage.clickOnBannerLink();
    }

    @Test (groups = "smoke", description = "This test captures all the links")
    public void checkLinksTest() throws InterruptedException{
        DemoQaHomePage demoQaHomePage = new DemoQaHomePage(page);
        demoQaHomePage.checkLinks();
    }


    @AfterMethod
    public void closeBrowser(ITestResult result) {
        tearDown(result);
    }

}
