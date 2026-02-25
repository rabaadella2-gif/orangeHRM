package StepDef;

import org.junit.Assert;
import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Page.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDef {
	
	
	@When("utilisateur clique sur le menu {string}")
	public void utilisateur_clique_sur_le_menu(String menu) {
	   HomePage page = new HomePage();
			   page.clickOnMenu(menu);
	   
	}
	@Then("la page de menu est affiche {string}")
	public void la_page_de_menu_est_affiche(String menu) {
	    HomePage page = new HomePage();
	    String actualMessage = page.verifmessageMenu();
	    Assert.assertEquals(menu, actualMessage);
	    	Config.driver.quit();	
	}
}
