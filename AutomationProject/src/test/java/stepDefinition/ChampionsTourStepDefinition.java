package stepDefinition;

import org.openqa.selenium.By;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class ChampionsTourStepDefinition extends BaseStepDefinition
{
	@Given("User is on Pga Tour Champions site")
	public void user_is_on_pga_tour_champions_site()
	{
	    driver.get("https://www.pgatour.com/pgatour-champions");
	}
	@Then("User validates the {string} options")
	public void user_validates_the_options(String menu) 
	{
	    String menuOption=driver.findElements(By.xpath("(//ul[@class='NavContainer_navList__WgLdA'])[2]/li/a")).get(0).getText();
	    Assert.assertEquals(menuOption, menu);
	}
}
