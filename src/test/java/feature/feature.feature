Feature: Search receipes by nutrients

Scenario:
To retrieve receipes by searching nutrients
Given BaseUri is set
When I send GET request to retrieve data
Then I validate the response statusCode

