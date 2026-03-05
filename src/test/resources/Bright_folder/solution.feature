Feature: This is a login feature for verify login functionality

Scenario: Verify User can login

Given Launch URL
When Click login
Then Enter Username
Then Enter Password
Then Verify User can login
