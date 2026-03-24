@Restrictions @All @Firefox @IE @Edge @Safari @Sanity @Daily @Weekly
Feature: Modify Restrictions
  As a user with access to retrictions feature
  I want to be able to modify the restrictions set for a page

  Background: 
    Given I navigate to login page
    When I login as "space-admin"
    And I click Confluence
    Then I am navigated to the Confluence Activity Feed
    When I create a "Blank Page" in "Naj Space Atlassian" Space
    And I enter Page Title starting with "Naj Restriction Testing"
    And I publish my page
    And I retrieve the URL of my page
    And I logout from Confluence

  Scenario Outline: Site admin, space admin, users with access or has a group that has access can modify restrictions
    Given I navigate to login page
    And I login as "<account"
    And I click Confluence
    When I navigate to the page created above
    And I click on the restrictions Icon
    Then I "can" modify restrictions
    When I change the restriction to "<restriction option to test>"
    And I can add the below users or group with their access in "<restriction option to test>" restrictions with "<page access>" page access
      | user or group   |
      | Thor Automation |
    And I apply the change
    And I click on the restrictions Icon
    Then I can see the restriction is set to "<restriction option to test>"
    And I can find my user in the list of users in "<restriction option to test>" restrictions with "<myAccess>" access
    And I can find the below users or group with their access in "<restriction option to test>" restrictions
      | user or group   | page access       |
      | Thor Automation | <page access>     |
      | Everyone        | <everyone access> |
    When I click cancel
    And I delete the page
    And I confirm that I want to delete the page
    Then I am navigated to the "Naj Space Atlassian" Home Page
    When I logout from Confluence
    Then I am navigated back to the login page

    Examples: 
      | account         | restriction option to test     | page access       | everyone access | myAccess          |
      | site-admin      | Editing restricted             | Can edit          | Can view        | Can edit          |
      | space-admin     | Viewing and editing restricted | Can view and edit | Has no access   | Can view and edit |
      | Basic - Ironman | Editing restricted             | Can edit          | Can view        | Can edit          |
      | Basic - Hulk    | Viewing and editing restricted | Can view          | Has no access   | Can view and edit |

  Scenario Outline: Users without access or has a group that has no access in restrictions cannot modify restrictions
    Given I navigate to login page
    And I login as "<account>"
    And I click Confluence
    When I navigate to the page created above
    And I click on the restrictions Icon
    Then I "cannot" modify restrictions
    When I click cancel
    And I logout from Confluence
    Then I am navigated back to the login page

    Examples: 
      | account                 |
      | Basic - Thor            |
      | Basic - Captain America |
