Feature: API Validation

  Scenario: Validate GET request response
    Given user sends GET request
    Then validate path ip and headers

  Scenario: Validate POST request response
    Given user sends POST request with order payload
    Then validate customer payment and product information
