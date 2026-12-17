Feature: ITF
@itf
Scenario: Navigate to tennis tour page
Given User is on ITF portal
When User clicks on below link
|tourName|
|Beach Tennis World Tour|
|World Tennis Masters Tour|
|Men's World Tennis Tour|
Then the user is navigated to the corresponding page
