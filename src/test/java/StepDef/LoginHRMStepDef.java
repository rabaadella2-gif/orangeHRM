package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Page.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginHRMStepDef {
	

	@Given("Admin is on login Page")
	public void admin_is_on_login_page() {
	    Config.driver=new ChromeDriver();
	    Config.maximizewindow();
	    String url="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	    Config.driver.get(url);
	    }
	@When("Admin entre Correct username {string} and correct password {string}")
	public void admin_entre_correct_username_and_correct_password(String user, String password) {
	    LoginPage page = new LoginPage();
	    page.connect(user, password);
	    		
	}
	@Then("Admin is directed to the home page that contains message {string}")
	public void admin_is_directed_to_the_home_page_that_contains_message(String verif) {
	    LoginPage page = new LoginPage();
	    page.verifMSGlogin(verif);
	    Config.driver.quit();
	}
	@When("Admin enter incorrect username {string} and incorrect password {string}")
	public void admin_enter_incorrect_username_and_incorrect_password(String username, String password) {
	LoginPage x = new LoginPage();
			x.connect(username, password);
	}


	@Then("Admin is still on login Page that contains message {string}")
	public void admin_is_still_on_login_page_that_contains_message(String verif) {
        LoginPage x = new LoginPage ();
        		x.verifincorrect(verif);
        		Config.driver.quit();
	}
}
