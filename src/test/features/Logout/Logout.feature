@Logout @All @Firefox @IE @Edge @Safari @Sanity @Daily @Weekly
Feature: Logout
  As a user
  I want to be able to logout from any Atlassian Product

#Sample ONLY
  Background: 
    Given I navigate to login page
    When I login as "space-admin"
    Then I am navigated to the Atlassian Start Page

  Scenario: Logout from Confluence
    When I click Confluence
    Then I am navigated to the Confluence Activity Feed
    When I logout from Confluence
    Then I am navigated back to the login page

  Scenario: Logout from Atlassian Start Page
    When I logout from Atlassian Start Page
    Then I am navigated back to the login page
