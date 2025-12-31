Feature: Automationexercise User Application CRUD operation

  @sanity @regression
  Scenario Outline: User should create new user
    Given Automationexercise application is running
    When I enter user detail name "<name>" email "<email>" title "<title>"  birthdate "<birthdate>" birthmonth "<birthmonth>" birthyear "<birthyear>" firstname "<firstname>" lastname "<lastname>" company "<company>" address "<address1>" address "<address2>" country "<country>" zipcode "<zipcode>" state "<state>" city "<city>" mobilenumber "<mobilenumber>" password "<password>"
    Then I verify the successfully message "User created!"
    Examples:
      | name                    | email                      | title | birthdate | birthmonth | birthyear | firstname | lastname    | company      | address1                  | address2     | country        | zipcode | state   | city       | mobilenumber  | password    |
      | Pede.avi                | mbrelsford0@jigsy.com      | Mr    | 23        | 1          | 1992      | Mathian   | Brelsford   | Quatz        | 64462 Mendota Hill        | Suite 55     | United Kingdom | RH5     | England | Sutton     | +447758976531 | gaurang17@n |
      | LoremInteger.jpeg       | wmcclory1@amazon.co.uk     | Mr    | 24        | 5          | 1995      | Warren    | McClory     | Meedoo       | 8960 Banding Pass         | Apt 1646     | United Kingdom | B40     | England | Birmingham | +447758976532 | gaurang17@n |
      | VivamusIn.avi           | agidney2@shutterfly.com    | Mr    | 24        | 9          | 1987      | Alexander | Gidney      | Yombu        | 93 Duke Trail             | PO Box 51143 | United Kingdom | NG22    | England | Milton     | +447758976533 | gaurang17@n |
      | CubiliaCuraeDuis.xls    | ucharon3@joomla.org        | Mrs   | 25        | 7          | 1954      | Ursuline  | Charon      | Trupe        | 7585 Bluestem Park        | Suite 67     | United Kingdom | DT10    | England | Kingston   | +447758976534 | gaurang17@n |
      | NonQuam.doc             | ridle4@vinaora.com         | Mr    | 23        | 9          | 1978      | Raddie    | Idle        | Pixope       | 9647 Washington Terrace   | 20th Floor   | United Kingdom | SW1E    | England | London     | +447758976535 | gaurang17@n |
      | Quis.mp3                | gvarfalameev5@answers.com  | Mr    | 1         | 4          | 2000      | Goran     | Varfalameev | Thoughtworks | 6855 Rusk Avenue          | 1st Floor    | United Kingdom | BD7     | England | Bradford   | +447758976536 | gaurang17@n |
      | MassaQuis.mp3           | vpaskins6@twitter.com      | Mrs   | 14        | 3          | 2001      | Virginia  | Paskins     | Divape       | 03032 Messerschmidt Court | Apt 326      | United Kingdom | GU32    | England | Weston     | +447758976537 | gaurang17@n |
      | IdLigulaSuspendisse.png | rcraddock7@photobucket.com | Mr    | 18        | 4          | 2004      | Reginauld | Craddock    | Voonyx       | 140 Prentice Crossing     | Suite 57     | United Kingdom | BD23    | England | Thorpe     | +447758976538 | gaurang17@n |
      | AmetEleifend.mov        | segel8@disqus.com          | Mrs   | 19        | 8          | 2005      | Silva     | Egel        | Skibox       | 658 Roth Road             | Suite 15     | United Kingdom | B40     | England | Birmingham | +447758976539 | gaurang17@n |
      | EuMiNulla.mp3           | rpail9@msn.com             | Mrs   | 15        | 9          | 1980      | Roberta   | Pail        | Jayo         | 85272 Scofield Center     | Suite 32     | United Kingdom | BH21    | England | East End   | +447758976540 | gaurang17@n |

  @crud
  Scenario Outline: User get detail of created user by email id
    Given Automationexercise application is running
    When  I enter user email id "<email>"
    Then I verify user detail
    Examples:
      | email                      |
      | mbrelsford0@jigsy.com      |
      | wmcclory1@amazon.co.uk     |
      | agidney2@shutterfly.com    |
      | ucharon3@joomla.org        |
      | ridle4@vinaora.com         |
      | gvarfalameev5@answers.com  |
      | vpaskins6@twitter.com      |
      | rcraddock7@photobucket.com |
      | segel8@disqus.com          |
      | rpail9@msn.com             |


  Scenario Outline: User should create new user
    Given Automationexercise application is running
    When I update user detail name "<name>" email "<email>" title "<title>"  birthdate "<birthdate>" birthmonth "<birthmonth>" birthyear "<birthyear>" firstname "<firstname>" lastname "<lastname>" company "<company>" address "<address1>" address "<address2>" country "<country>" zipcode "<zipcode>" state "<state>" city "<city>" mobilenumber "<mobilenumber>" password "<password>"
    Then I verify the update successfully message "User updated!"
    Examples:
      | name                    | email                      | title | birthdate | birthmonth | birthyear | firstname | lastname    | company      | address1                  | address2     | country        | zipcode | state   | city       | mobilenumber  | password    |
      | Pede.avi                | mbrelsford0@jigsy.com      | Mr    | 23        | 1          | 1992      | Mathian   | Brelsford   | Quatz        | 64462 Mendota Hill        | Suite 55     | United Kingdom | RH5     | England | Sutton     | +447758976531 | gaurang17@n |
      | LoremInteger.jpeg       | wmcclory1@amazon.co.uk     | Mr    | 24        | 5          | 1995      | Warren    | McClory     | Meedoo       | 8960 Banding Pass         | Apt 1646     | United Kingdom | B40     | England | Birmingham | +447758976532 | gaurang17@n |
      | VivamusIn.avi           | agidney2@shutterfly.com    | Mr    | 24        | 9          | 1987      | Alexander | Gidney      | Yombu        | 93 Duke Trail             | PO Box 51143 | United Kingdom | NG22    | England | Milton     | +447758976533 | gaurang17@n |
      | CubiliaCuraeDuis.xls    | ucharon3@joomla.org        | Mrs   | 25        | 7          | 1954      | Ursuline  | Charon      | Trupe        | 7585 Bluestem Park        | Suite 67     | United Kingdom | DT10    | England | Kingston   | +447758976534 | gaurang17@n |
      | NonQuam.doc             | ridle4@vinaora.com         | Mr    | 23        | 9          | 1978      | Raddie    | Idle        | Pixope       | 9647 Washington Terrace   | 20th Floor   | United Kingdom | SW1E    | England | London     | +447758976535 | gaurang17@n |
      | Quis.mp3                | gvarfalameev5@answers.com  | Mr    | 1         | 4          | 2000      | Goran     | Varfalameev | Thoughtworks | 6855 Rusk Avenue          | 1st Floor    | United Kingdom | BD7     | England | Bradford   | +447758976536 | gaurang17@n |
      | MassaQuis.mp3           | vpaskins6@twitter.com      | Mrs   | 14        | 3          | 2001      | Virginia  | Paskins     | Divape       | 03032 Messerschmidt Court | Apt 326      | United Kingdom | GU32    | England | Weston     | +447758976537 | gaurang17@n |
      | IdLigulaSuspendisse.png | rcraddock7@photobucket.com | Mr    | 18        | 4          | 2004      | Reginauld | Craddock    | Voonyx       | 140 Prentice Crossing     | Suite 57     | United Kingdom | BD23    | England | Thorpe     | +447758976538 | gaurang17@n |
      | AmetEleifend.mov        | segel8@disqus.com          | Mrs   | 19        | 8          | 2005      | Silva     | Egel        | Skibox       | 658 Roth Road             | Suite 15     | United Kingdom | B40     | England | Birmingham | +447758976539 | gaurang17@n |
      | EuMiNulla.mp3           | rpail9@msn.com             | Mrs   | 15        | 9          | 1980      | Roberta   | Pail        | Jayo         | 85272 Scofield Center     | Suite 32     | United Kingdom | BH21    | England | East End   | +447758976540 | gaurang17@n |


  Scenario Outline: User delete the user from application
    Given Automationexercise application is running
    When  I enter user email id "<email>" and password "<password>"
    Then I verify user delete account message "Account deleted!"
    Examples:
      | email                      | password    |
      | mbrelsford0@jigsy.com      | gaurang17@n |
      | wmcclory1@amazon.co.uk     | gaurang17@n |
      | agidney2@shutterfly.com    | gaurang17@n |
      | ucharon3@joomla.org        | gaurang17@n |
      | ridle4@vinaora.com         | gaurang17@n |
      | gvarfalameev5@answers.com  | gaurang17@n |
      | vpaskins6@twitter.com      | gaurang17@n |
      | rcraddock7@photobucket.com | gaurang17@n |
      | segel8@disqus.com          | gaurang17@n |
      | rpail9@msn.com             | gaurang17@n |

