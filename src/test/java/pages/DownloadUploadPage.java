package pages;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import java.nio.file.Paths;
import java.util.*;

public class DownloadUploadPage extends BaseClass {

    public DownloadUploadPage(Page page) {
        super(page);
    }

        private final Locator elementTile = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Elements"));
        private final Locator uploadAndDownloadSection = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Upload and Download"));
        private final Locator downloadButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Download"));
        private final Locator chooseFile = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Choose File"));


    public void clickOnElementTile(){
        elementTile.click();
    }

    public void clickOnUploadAndDownloadSection(){
        uploadAndDownloadSection.click();
    }

    public void downloadFile(){
        Download download = page.waitForDownload(() -> {
            downloadButton.click();
        });
    }

    public void uploadFile(){
        chooseFile.setInputFiles(Paths.get("C:\\Users\\rayha\\OneDrive\\Documents\\mvn commands.txt"));
        //chooseFile.setInputFiles(Paths.get("test file.rtf"));
    }

}
