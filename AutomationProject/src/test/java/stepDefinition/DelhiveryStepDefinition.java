package stepDefinition;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class DelhiveryStepDefinition extends BaseStepDefinition
{
	@Given("delhivery portal is open")
	public void delhivery_portal_is_open() 
	{
	    driver.get("https://www.delhivery.com/");
	}
	@Then("User is on homepage of Delhivery portal")
	public void user_is_on_homepage_of_delhivery_portal() 
	{
	    Assert.assertEquals(driver.getCurrentUrl(), "https://www.delhivery.com/");
	}
}
