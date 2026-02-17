Feature: Checking Login & Logout Functionalities of Swag Labs

Scenario: EndToEnd Testing Swag Labs functionalities

	Given User should open Chrome browser
	When User should enter URL in Browser
	When User should Navigate Home Page
	And Enter Username and Password 
	And Click on login PushButton
	Then Message displayed Swag Labs successfully.
	Then Place hand over on Sauce Labs Backpack item and click
	Then Click on Add to cart PushButton
	Then Click on continue shopping PushButton
	And User should Place handover on Sauce Labs Bike Light item
	And Click on Add to cart PushButton
	And Click on checkout
	Then User Should Quit Swag Labs Application
