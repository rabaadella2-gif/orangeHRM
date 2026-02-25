package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Page.LoginPage;
import io.cucumber.java.en.Given;

public class CommunStepDef {

	@Given("utilisateur est connecte avec le bon username {string} et le bon password {string}")
	public void utilisateur_est_connecte_avec_le_bon_username_et_le_bon_password(String username, String password) {
	   Config.driver= new ChromeDriver();
	   Config.maximizewindow();
	   String url = "https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers";
	   Config.driver.get(url);
	   LoginPage p = new LoginPage();
	   p.connect(username, password);
	}
}
