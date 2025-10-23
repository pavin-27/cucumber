
Feature: login funtionality

Scenario: check login is succesfull with valid credentials
	Given  user is on login page
	When  user enter username and password
	And  click login button
	Then  user is navigated to home page
