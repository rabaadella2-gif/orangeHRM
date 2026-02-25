package Page;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class HomePage {

	@FindBy(xpath="/html/body/div/div[1]/div[1]/aside/nav/div[2]/ul/li/a")
	List<WebElement> menus;
	
	@FindBy(xpath="/html/body/div/div[1]/div[1]/header/div[1]/div[1]/span/h6[1]")
	WebElement verifm;
	
	public HomePage() {
		PageFactory.initElements(Config.driver, this);
	}
	
	
	public void clickOnMenu(String menuname) {
		try {
		for(WebElement menu:menus) {
			if(menu.getText().contains(menuname)) {
			menu.click();	
			}
		}
		}catch (Exception e) {
			// TODO: handle exception
		}
		}
	public String verifmessageMenu() {
		String actualText = verifm.getText();
		return actualText;
		
	}
	
}
