package stepDefinations;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.*;
import pageObjects.SignupObjects;
import utils.TestContextSetup;

public class Signup {
	
	public WebDriver driver;
	public TestContextSetup testContextSetup;
	public SignupObjects signuppage;
	public Signup(TestContextSetup testContextSetup)
	{
		this.testContextSetup = testContextSetup;
		signuppage = testContextSetup.masterPageObjects.signupPageobject();
	}
	

@Given("User is on the Personal Info page")
public void user_is_on_the_personal_info_page() throws InterruptedException {
    // Write code here that turns the phrase above into concrete actions
	signuppage.clickCreatePatientAccount();
	
}
@When("User enters {string} in First Name")
public void user_enters_in_first_name(String fname) {
	signuppage.enterFirstName(fname);
   
}
@When("User enters {string} in Middle Name")
public void user_enters_in_middle_name(String mname) {
	signuppage.enterMiddleName(mname);
   
}
@When("User enters {string} in Last Name")
public void user_enters_in_last_name(String lname) {
	signuppage.enterLastName(lname);
   
}
@When("User selects date of birth")
public void user_selects_date_of_birth() {
	signuppage.DateofBirthSelection();
   
}
@When("User selects gender")
public void user_selects_gender() {
    // Write code here that turns the phrase above into concrete actions
	signuppage.selectGender();
}
@When("User enters email {string}")
public void user_enters_email(String email) {
	signuppage.enterEmail(email);

}
@When("User selects and enters phone number {string}")
public void user_selects_and_enters_phone_number(String phone) {
    // Write code here that turns the phrase above into concrete actions
	signuppage.EnterPhoneNumber(phone);
}
@When("User enters password")
public void user_enters_password() {
    // Write code here that turns the phrase above into concrete actions
	signuppage.enterPass();
}
@When("User confirms password")
public void user_confirms_password() {
    // Write code here that turns the phrase above into concrete actions
	signuppage.confirmPass();
	
}
@When("User clicks Next")
public void user_clicks_next() {
    // Write code here that turns the phrase above into concrete actions
	signuppage.movetoAdditionalInfo();
}
@Then("User should navigate to the Additional Info page")
public void user_should_navigate_to_the_additional_info_page() {
    // Write code here that turns the phrase above into concrete actions
   
}


}
