@Login @All @Firefox @IE @Edge @Safari @Sanity @Daily @Weekly
Feature: Login Feature
  I want to be able to Login using accounts with different accesses

  #Sample ONLY
  Scenario Outline: Login using Different Users
    Given I navigate to login page
    When I login as "<account>"
    Then I am navigated to the Atlassian Start Page
    When I click Confluence
    Then I am navigated to the Confluence Activity Feed
    When I logout from Confluence
    Then I am navigated back to the login page

    Examples: 
      | account         |
      | site-admin      |
      | space-admin     |
      | Basic - Ironman |
