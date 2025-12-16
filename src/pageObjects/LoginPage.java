package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Framework.AbstractComponent;

public class LoginPage extends AbstractComponent {
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//input[@type='email']")
	WebElement email;
	@FindBy(xpath="//input[@type='password']")
	WebElement password;
	@FindBy(name="login")
	WebElement loginButton;
	By errorMessage=By.cssSelector("div[class*='toast-message']");
	public void Login(String email, String password) {
		this.email.sendKeys(email);
	    this.password.sendKeys(password);
	    loginButton.click();
}
	public String errorMessage() {
		visibilityOfElement(errorMessage);
		return (driver.findElement(errorMessage)).getText();
	}
}