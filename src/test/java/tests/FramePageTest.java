package tests;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import pages.BaseClass;
import pages.FramePage;

public class FramePageTest extends BaseClass {

    @BeforeMethod
    public void runBeforeEachTestMethod(){
        setUp();
        openUrl("https://demoqa.com/");
    }

    @Test (groups = "smoke", description = "This test click create an account and fills the form")
    public void frameValidationTest() throws InterruptedException{
        FramePage framePage = new FramePage(page);
        framePage.frameValidation();
    }

    @AfterMethod
    public void closeBrowser(ITestResult result) {
        tearDown(result);
    }
}
