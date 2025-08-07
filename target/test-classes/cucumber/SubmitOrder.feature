@tag
Feature: Purchase the order from Ecommerce website

Background:
Given Landing on the Ecommerce webpage


  @SubmitOrder
  Scenario Outline: Positive test of Submitting the order
    Given Logged in with usernmae <username> and password <password>
    When I add product <productName> to cart
    And Checkout <productName> and submit the order
    Then Validate the Last Page

    Examples: 
      | username  							| password		 | productName  |
      | rashmigomkale@gmail.com | Rashmi@2804  | ADIDAS ORIGINAL |
      #| name2 |     7 | Fail    |
