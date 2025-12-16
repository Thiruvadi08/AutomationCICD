package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Framework.AbstractComponent;

public class LandingPage extends AbstractComponent{
    WebDriver driver;
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void LaunchUrl() {
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	@FindBy(xpath="//a[@class='text-reset']")
	WebElement registerHere;
	@FindBy(css="input[formcontrolname='firstName'")
	WebElement firstName;
	@FindBy(id="lastName")
	WebElement lastName;
	@FindBy(xpath="//input[@type='email']")
	WebElement email;
	@FindBy(id="userMobile")
	WebElement phoneNumber;
	@FindBy(xpath="//select/option[text()='Engineer']")
	WebElement occupation;
	@FindBy(css="input[value='Male']")
	WebElement gender;
	@FindBy(xpath="//input[@id='userPassword']")
	WebElement password;
	@FindBy(id="confirmPassword")
	WebElement confirmPassword;
	@FindBy(xpath="//input[@type='checkbox']")
	WebElement checkbox;
	@FindBy(name="login")
	WebElement registerButton;
	@FindBy(xpath="//button[text()='Login']")
	WebElement loginButton;
	By successMessage=By.cssSelector("h1.headcolor");
	String userInfo[]= {"Thiruvadi","Ulaganathan","ulaganathanthiruvadi116@gmail.com","9486586358","Thiruvadi8@"};
	public String[] SignUp() {
	    registerHere.click();
	    firstName.sendKeys(userInfo[0]);
	    lastName.sendKeys(userInfo[1]);
	    email.sendKeys(userInfo[2]);
	    phoneNumber.sendKeys(userInfo[3]);
	    occupation.click();
	    gender.click();
	    password.sendKeys(userInfo[4]);
	    confirmPassword.sendKeys(userInfo[4]);
	    checkbox.click();
	    registerButton.click();
	    this.visibilityOfElement(successMessage);
	    Assert.assertEquals(driver.findElement(successMessage).getText(), "Account Created Successfully");
	    loginButton.click();
	    return new String[]{userInfo[2], userInfo[4]};
	}
}
