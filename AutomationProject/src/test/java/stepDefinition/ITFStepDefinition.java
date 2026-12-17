package stepDefinition;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ITFStepDefinition extends BaseStepDefinition
{
	String tourName;
	@Given("User is on ITF portal")
	public void user_is_on_itf_portal() 
	{
	    driver.get("https://www.world.tennis/en/");
	}
	@When("User clicks on below link")
	public void user_clicks_on_below_link(io.cucumber.datatable.DataTable dataTable) 
	{
	   List<Map<String,String>> dataList=dataTable.asMaps(String.class,String.class);
	   WebElement tourMenuLink=driver.findElement(By.xpath("//a[text()='Tours']"));
	   actions.moveToElement(tourMenuLink).perform();
	   tourName=dataList.get(2).get("tourName");
	   driver.findElement(By.xpath("(//p[text()='Tours'])[1]/../child::ul/li//a[text()=\""+tourName+"\"]")).click();  
	}
	@Then("the user is navigated to the corresponding page")
	public void the_user_is_navigated_to_the_corresponding_page() 
	{
	    Assert.assertEquals(driver.findElement(By.xpath("(//div[@class='breadcrumb']//li)[2]")).getText().toUpperCase(), tourName.toUpperCase());
	}

}
