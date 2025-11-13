Feature: User Onboarding - Personal Info

  Scenario: Successful submission of personal information
    Given User is on the Personal Info page
    When User enters "Tejas" in First Name
    And User enters "Ramesh" in Middle Name
    And User enters "Patil" in Last Name
    And User selects date of birth
    And User selects gender
    And User enters email "tejas.patil@example.com"
    And User selects and enters phone number "9876543210"
    And User enters password
    And User confirms password
    And User clicks Next
    Then User should navigate to the Additional Info page
