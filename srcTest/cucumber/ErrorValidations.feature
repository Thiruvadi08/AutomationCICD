@tag
Feature: Invalid login to Ecommerce website
 I want to validate the login error

@ErrorLogin
 Scenario Outline: Negative test of logging in the site
 Given I landed on Ecommerce page
 When Logged in with <username> and <password>
 Then "Incorrect email or password." message displayed on login page
 
 Examples:
   | username 						   | password   |
   | ulaganathanthiruvadi108@gmail.com | Thiruadi8@ |
