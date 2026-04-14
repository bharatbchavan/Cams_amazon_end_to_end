package AllWebpagerelated_Class;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class All_shoes_page {

    WebDriver driver;
    WebDriverWait wt;

    // declaration
    @FindBy(xpath = "//span[text()='Hello, sign in']")
    private WebElement hover;

    @FindBy(xpath = "(//span[text()='Sign in'])[1]")
    private WebElement clickon;

    @FindBy(id = "ap_email_login")
    private WebElement Emailornumberfield;

    @FindBy(id = "continue")
    private WebElement continuCTA;

    @FindBy(id = "ap_password")
    private WebElement passw;

    @FindBy(id = "signInSubmit")
    private WebElement clicksign;

    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchfied1;

    @FindBy(xpath = "//div[@class=\"a-section a-spacing-base desktop-grid-content-view\"]")
    private List<WebElement> allshoes;

  //initilization
    public All_shoes_page(WebDriver driver) {
        this.driver = driver;   
        this.wt = new WebDriverWait(driver, Duration.ofSeconds(10)); // 🔥 FIX
        PageFactory.initElements(driver, this);
    }

    // methods

    public void moushover() {
        wt.until(ExpectedConditions.visibilityOf(hover));
        new Actions(driver).moveToElement(hover).perform();
    }

    public void clikonwe() {
        wt.until(ExpectedConditions.elementToBeClickable(clickon));
        clickon.click();
    }

    public void insertthevalue() {
        wt.until(ExpectedConditions.visibilityOf(Emailornumberfield));
        Emailornumberfield.sendKeys("9119424390");
    }

    public void clickonl() {
        wt.until(ExpectedConditions.elementToBeClickable(continuCTA));
        continuCTA.click();
    }

    public void passwordfield() {
        wt.until(ExpectedConditions.visibilityOf(passw));
        passw.sendKeys("Ayansh@5237");
    }

    public void clickonsignCTA() {
        wt.until(ExpectedConditions.visibilityOf(clicksign));
        clicksign.click();
    }

    public void search2() {
        wt.until(ExpectedConditions.visibilityOf(searchfied1));
        searchfied1.sendKeys("shoes" + Keys.ENTER);
    }

    public void clickonfirstproduct() throws Exception {
       // wt.until(ExpectedConditions.visibilityOfAllElements(allshoes));
    	Thread.sleep(5000);
       System.out.println(allshoes.size());
       
       allshoes.get(1).click();
     
    }
}