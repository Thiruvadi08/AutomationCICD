@tag
Feature: Purchase order from Ecommerce website
 I want to purchase a product from the site
 Background: 
 Given I landed on Ecommerce page

@Regression
 Scenario Outline: Positive test of submitting the order
 Given Logged in with <username> and <password>
 When I add a <productName> to cart
 And Checkout <username> and submit the order
 Then "THANKYOU FOR THE ORDER." message displayed on confirmation page
 
 Examples:
   | username 						   | password    | productName |
   | ulaganathanthiruvadi108@gmail.com | Thiruvadi8@ | ZARA COAT 3 |
