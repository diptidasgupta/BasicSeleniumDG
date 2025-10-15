package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pom1 {
	
	WebDriver driver;
	
	//Step: Declaration
	//@use FindBy annotation and pass locate
	@FindBy(id= "gender-female")
	private WebElement GenderMaleRadioButton;
	
	@FindBy (id = "FirstName")
	private WebElement FirstName;
	
	@FindBy (id ="LastName")
	private WebElement Lastname;
	
	@FindBy (name = "Email")
	private WebElement Email;
	
	@FindBy (xpath = "//input[@name='password']")
	private WebElement passwd;
	
	@FindBy (id = "confirmPassword")
	private WebElement Confirmpasswd;
	
	//Step 2: Initialization
	public Pom1(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getGenderMaleRadioButton() {
		return GenderMaleRadioButton;
	}

	public WebElement getFirstName() {
		return FirstName;
	}

	public WebElement getLastname() {
		return Lastname;
	}

	public WebElement getEmail() {
		return Email;
	}

	public WebElement getPasswd() {
		return passwd;
	}

	public WebElement getConfirmpasswd() {
		return Confirmpasswd;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
