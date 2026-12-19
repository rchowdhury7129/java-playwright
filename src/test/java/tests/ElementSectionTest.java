package tests;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.BaseClass;
import pages.ElementPage;

public class ElementSectionTest extends BaseClass {

    @DataProvider
    public static Object[][] invalidEmailData() {
        return new Object[][]{};
    }

    @BeforeMethod
    public void runBeforeEachTestMethod(){
        setUp();
        openUrl("https://demoqa.com/");
    }



    @Test (dataProvider = "invalidEmailData", groups = {"regression"},
            description = "An invalid email is rejected and nothing is shown")
    public void fillingTextBoxTest(String fullName, String email,
                                   String currentAddress, String permanentAddress) throws InterruptedException{
        ElementPage elementPage = new ElementPage(page);
        elementPage.textBoxFunction();
    }

    /*
        @Test (groups = "smoke", description = "This test click element links")
    public void fillingTextBoxTest() throws InterruptedException{
        ElementPage elementPage = new ElementPage(page);
        elementPage.textBoxFunction();
    }
     */

    @Test (groups = "regression", description = "This test click element links")
    public void checkBoxTest() throws InterruptedException{
        ElementPage elementPage = new ElementPage(page);
        elementPage.checkBoxTest();
    }

    @Test (groups = "regression1", description = "This test click element links")
    public void radioButtonTest() throws InterruptedException{
        ElementPage elementPage = new ElementPage(page);
        elementPage.radioButtonTest();
    }

    @Test
    public void buttonsTest() throws InterruptedException{
        ElementPage elementPage = new ElementPage(page);
        elementPage.buttonsTest();
    }

    @Test
    public void clickOnRadioButton() throws InterruptedException{
        ElementPage elementPage = new ElementPage(page);
        elementPage.clickOnRadioButton();
    }

    @Test
    public void webTableTest() throws InterruptedException{
        ElementPage elementPage = new ElementPage(page);
        elementPage.webTableTest();
    }

    @Test
    public void validateValidAndBrokenLinks() throws InterruptedException{
        ElementPage elementPage = new ElementPage(page);
        elementPage.validateValidAndBrokenLinks();
    }

    @AfterMethod
    public void closeBrowser(ITestResult result) {
        tearDown(result);
    }

    /*
    @Test
    public void runner() throws InterruptedException {

        clickElementLinkTest();
        checkBoxTest();
        radioButtonTest();
        buttonsTest();
        clickOnRadioButton();
        webTableTest();
        validateValidAndBrokenLinks();
    }*/

}
