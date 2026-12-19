package pages;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.MouseButton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import javax.lang.model.element.Element;


public class ElementPage extends BaseClass {

    private static final String ELEMENTLINK = "Elements";
    private static final String LISTOFITEMSINELEMENT = "//ul[@class='menu-list']/child::li";
    private static final String SUBMITBUTTON = "#submit";


    protected Logger log = LogManager.getLogger(getClass());


    public ElementPage(Page page) {
        super(page);
    }

    public void textBoxFunction() throws InterruptedException {
        Locator elementLink = page.getByText(ELEMENTLINK);
        elementLink.click();
        //Printing the page title
        page.title();
        System.out.println(page.title());
        //Validate by Assertion that we are on the right page.
        Assert.assertEquals(page.title(),"demosite");

        //Fill the text box form
        Locator listOfItemsInElement = page.locator(LISTOFITEMSINELEMENT).nth(0);
        listOfItemsInElement.click();

        Locator submitButton = page.locator(SUBMITBUTTON);
        submitButton.isVisible();

        //fill the form
        log.info("fill in the form");
        helperFunction_FillTheForm("Full Name", "John doe");
        helperFunction_FillTheForm("name@example.com", "Johndoe@gmail.com");
        helperFunction_FillTheForm("Current Address", "123 main st");

        //log.info("");

        page.locator("#permanentAddress").fill("123 main st, Colorado");
        submitButton.click();

    }

    public void checkBoxTest() {

        Locator elementLink = page.getByText("Elements");
        elementLink.click();

        Locator checkBox = page.locator("//ul[@class='menu-list']/child::li").nth(1);
        checkBox.click();
        Locator checkBox2 = page.locator("[role=checkbox]");
        //Make sure the checkBox is not checked initially
        Boolean bol = checkBox2.isChecked();
        Assert.assertFalse(bol);

        //Make sure the checkBox is checked after clicking
        checkBox2.click();
        Assert.assertTrue(checkBox2.isChecked());

        //Assertion for visible text
        page.getByText("You have selected :").isVisible();
        page.getByText("home", new Page.GetByTextOptions().setExact(true)).isVisible();
        page.getByText("desktop", new Page.GetByTextOptions().setExact(true)).isVisible();

    }

    public void helperFunction_FillTheForm(String locatorValue, String dataValue ){
        page.getByPlaceholder(locatorValue).fill(dataValue);
    }
    public void radioButtonTest() {

        Locator elementLink = page.getByText("Elements");
        elementLink.click();

        Locator radioButton = page.locator("//ul[@class='menu-list']/child::li").nth(2);
        radioButton.click();
        Locator radioYesButton = page.locator("//input[@id='yesRadio']");
        Locator radioImpressiveButton = page.locator("//input[@id='impressiveRadio']");

        boolean bool1 = radioYesButton.isChecked();
        Assert.assertFalse(bool1);
        radioYesButton.click();
        Assert.assertTrue(radioYesButton.isChecked());

        boolean bool2 = radioImpressiveButton.isChecked();
        Assert.assertFalse(bool2);
        radioImpressiveButton.click();
        Assert.assertTrue(radioImpressiveButton.isChecked());
    }

    public void buttonsTest() {
        Locator elementLink = page.getByText("Elements");
        elementLink.click();

        Locator radioButton = page.locator("//ul[@class='menu-list']/child::li").nth(4);
        radioButton.click();

        Locator doubleClickMe = page.locator("//button[@class='btn btn-primary']").nth(0);
        doubleClickMe.dblclick();
        assert page.getByText("You have done a double click").isVisible();
        Locator rightClickMe = page.locator("//button[@class='btn btn-primary']").nth(1);
        rightClickMe.click(
                new Locator.ClickOptions().
                        setButton(MouseButton.RIGHT));
        assert page.getByText("You have done a right click").isVisible();

        Locator clickMe = page.locator("//button[@class='btn btn-primary']").nth(2);
        clickMe.click();
        assert page.getByText("You have done a dynamic click").isVisible();

    }

    public void clickOnRadioButton(){
        Locator elementLink = page.getByText("Elements");
        elementLink.click();

        Locator radioButton = page.locator("//ul[@class='menu-list']/ child::li").nth(2);
                radioButton.click();
        Locator yesButton = page.getByLabel("Yes");
        yesButton.click();
        Assert.assertTrue(yesButton.isChecked());
        //The expected string appear
        Locator yesText = page.locator("//span[@class='text-success']");
       Assert.assertTrue(yesText.isVisible());

        Locator impressiveButton = page.getByLabel("Impressive");
        impressiveButton.click();
        Assert.assertTrue(impressiveButton.isChecked());

        Locator impressiveText = page.locator("//span[@class='text-success']");
        Assert.assertTrue(impressiveText.isVisible());
    }

    public void webTableTest(){
        Locator elementLink = page.getByText("Elements");
        elementLink.click();

        Locator webTableSection = page.locator("//ul[@class='menu-list']/ child::li").nth(3);
        webTableSection.click();

        page.getByText("First Name").isVisible();
        page.getByText("Last Name").isVisible();
        //page.getByText("Age").isVisible();
        page.locator("th:text-is('Age')").isVisible();
        page.getByText("Email").isVisible();
        page.getByText("Salary").isVisible();
        page.getByText("Department").isVisible();
        //page.getByText("Action").isVisible();
        page.locator("th:text-is('Action')").isVisible();

    }
    public void addARecord(){
        Locator addButton = page.locator("#addNewRecordButton");
        addButton.click();

        Locator firsNameField = page.locator("//input[@id='firstName']");
        firsNameField.fill("John");
        //Student will complete that
    }

//    the record is added to the table
    public void validateNewRecord(){
        Locator firstName = page.locator("//td[text()='John']");
        String fName= firstName.textContent();
        Assert.assertTrue(fName.contains("John"));

        Locator lastName = page.locator("//td[text()='Dow']");
        String lName= lastName.textContent();
        Assert.assertTrue(lName.contains("Dow"));

    }

    public void validateLinks(){
        Locator homeLink = page.locator("simpleLink");
        System.out.println("The way link text looks: "+homeLink.textContent());
        Page page2 = page.waitForPopup(() ->{
            homeLink.click();
        });

        page2.waitForLoadState();// it waits for page2 load successfully
        Locator elementLink = page.getByText("Elements");
        elementLink.isVisible();
    }

    public void validateValidAndBrokenLinks() throws InterruptedException {
        //valid link: takes you to expected page
        //invalid link: take you to an unexpected page.
        Locator elementLink = page.getByText("Elements");
        elementLink.click();

        Locator brokenLinkSection = page.locator("//ul[@class='menu-list']/ child::li").nth(6);
        brokenLinkSection.click();

        Locator validLink = page.getByText("Click Here for Valid Link");
        validLink.click();
        elementLink.isVisible();
        Thread.sleep(3000);
// how the link looks like
        String linkText = validLink.getAttribute("href");
        System.out.println("Url: " + linkText);

        //Test an invalid link
        Locator invalidLink = page.locator("//h1[@class='text-center']/following-sibling::a").nth(1);
        String broLinkText = invalidLink.getAttribute("href");
        System.out.println("Broken link: " + broLinkText);
        invalidLink.click();

//        Locator brokeLinkVisibleText = page.locator("//div[@id= 'content']/child::div/child::h3");
//        assertTrue(brokeLinkVisibleText.isVisible(), "1st assertion failed");

//        assertFalse(elementLink.isVisible(), "2nd assertion failed");
//        Thread.sleep(3000);

    }


    @Test
    public void runner() throws InterruptedException {
        setUp();
        openUrl("https://demoqa.com/");
        //clickElementLink();
        //checkBoxTest();
        //radioButtonTest();
        //buttonsTest();
        //clickOnRadioButton();
        webTableTest();
        //validateValidAndBrokenLinks();

    }


}
