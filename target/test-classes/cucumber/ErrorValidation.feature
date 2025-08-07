
@tag1
Feature: Error Validation
  I want to use this template for my feature file


  @ErrorValidation
  Scenario Outline: Validating error scenario
    Given Landing on the Ecommerce webpage
    Given Logged in with usernmae <username> and password <password>
    Then "Incorrect email or password." message is displayed

    Examples: 
      Examples: 
      | username  							| password		 |
      | rashmigomkale@gmail.com | Rashmi@28  | 
