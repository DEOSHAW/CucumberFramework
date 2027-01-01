Feature: Pga Tour Champions
@championstour
Scenario Outline: Validate Menu list
Given User is on Pga Tour Champions site
Then User validates the "<menu>" options
Examples:
|menu|
|Leaderboard|