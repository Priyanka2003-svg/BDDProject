Feature: Healthasyst Careers Page Verification

  Scenario: Check the text is present in Careers page
    Given User opens the Healthasyst website
    When User clicks on the Careers link
    And User clicks on the Click here button to open careers page
    Then Verify that the text Be a part of building something great is displayed
