
Feature: To validate Flipkart functinality

Background: 
  Given Launch the browser and enter url

@smoke
Scenario: To validate the search functionaliy
When Enter text in the Search field
And Click the search button
Then Search result should get displayed
And Take screenshot after the result
And Apply filters to the result
Then Take screenshot after the filter
And Click on the first result
Then Add to the cart 
And Take screenshot after addding to cart
Then Click place order 
And Take Screenshot after clicking on place order

@smoke
Scenario Outline: To test the search functianlity with diffrent values
When Enter "<text>" in the Search field
Then Search result should be displayed
Then Verify the reult
And Take  the screenshot and close  the browser

Examples:
|text|
|Mobiles|
|Tshirt|
|Tv|
|Bottles|

@tc003
    Scenario: Search product using data table
    Given To launch  browser and enter url
    When Enter the following text in the Search field
      | books       |
      | tv          |
      | watch       |
      | headphones  |
    Then Search results should get displayed for each product
    And Take screenshot  close browser