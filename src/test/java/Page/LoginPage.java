package Page;

import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class LoginPage {

	@FindBy(xpath="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")
	WebElement username;
	@FindBy(xpath="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")
	WebElement pwd;
	@FindBy(tagName="h6")
	WebElement verif;
	@FindBy(xpath="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/div/div[1]/div[1]/p")
	WebElement verifincorrect;
	
	

	public LoginPage() {
	PageFactory.initElements(Config.driver, this);
	}
	
	public void connect(String user,String password) {
		Config.attente(10);
		username.sendKeys(user);
		pwd.sendKeys(password+Keys.ENTER);
		
	}
	
	public void verifMSGlogin(String verifmsg ) {
	
	String actualText=verif.getText();
	Assert.assertEquals(verifmsg, actualText);
	}
	public void verifincorrect(String veriff ) {
		
		String actualText=verifincorrect.getText();
		Assert.assertEquals(veriff, actualText);
		}
}
