Feature: Register Account Functionality

Background:
Given User opens the application
When User navigates to register page from My Account

@Smoke @Regression @ui @TC_RF_001
Scenario: Register account using mandatory fields
	And User enters mandatory details 
	| FirstName      | abcd           |
	| LastName       | D              |
	| Telephone      | 1234567890     |
	| Password       | abcd1234	      |
	And User accepts privacy policy 
	And User submits the registration form
	Then Account should be created successfully and navigated to account success page
	When User continues from Account Success page 
	Then User should be navigated to Account page




 