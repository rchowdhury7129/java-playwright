package tests;
import org.testng.ITestResult;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import pages.BaseClass;
import pages.DownloadUploadPage;

public class DownloadUploadTest extends BaseClass{


    @BeforeMethod
    public void runBeforeEachTestMethod(){
        setUp();
        openUrl("https://demoqa.com/");
    }

    @Test
    public void validateDownloadButtonTest(){
        DownloadUploadPage downloadUploadPage = new DownloadUploadPage(page);
        downloadUploadPage.clickOnElementTile();
        downloadUploadPage.clickOnUploadAndDownloadSection();

        downloadUploadPage.downloadFile();
    }

    @Test
    public void validateUploadFileTest(){
        DownloadUploadPage downloadUploadPage = new DownloadUploadPage(page);
        downloadUploadPage.clickOnElementTile();
        downloadUploadPage.clickOnUploadAndDownloadSection();

        downloadUploadPage.uploadFile();

    }

    /*
    @Test (groups = "smoke", description = "This test downloads a file and uploads a files to site")
    public void downloadUploadFile() throws InterruptedException{
        DownloadUploadPage downloadUploadPage = new DownloadUploadPage(page);
        downloadUploadPage.downloadUploadFile();
    }

     */

    @AfterMethod
    public void closeBrowser(ITestResult result) {
        tearDown(result);
    }

}

