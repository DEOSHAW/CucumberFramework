package stepDefinition;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PspbStepDefinition extends BaseStepDefinition
{
	@Given("User is on PSPB portal")
	public void user_is_on_pspb_portal() 
	{
	    driver.get("https://www.pspb.in/");
	}
	@When("User navigates to statistics section")
	public void user_navigates_to_statistics_section()
	{
	   WebElement ourMission=driver.findElement(By.xpath("//h3[string()='Our Mission']"));
	   js.executeScript("arguments[0].scrollIntoView();", ourMission);
	}
	@Then("statistics are displayed")
	public void statistics_are_displayed() throws InterruptedException 
	{
	    List<WebElement> allStats=driver.findElements(By.cssSelector("div.p-3.justify-end>div>h4"));
	    wait.until(ExpectedConditions.visibilityOfAllElements(allStats));
	    Assert.assertEquals(allStats.get(0).getText(), "16 Oil Companies");
	    Assert.assertEquals(allStats.get(2).getText(), "TT Academy");
	    Assert.assertEquals(allStats.get(3).getText(), "Sports Calendar");
	}

}
