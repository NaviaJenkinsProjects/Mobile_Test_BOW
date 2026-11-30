
Feature: Login to Navia Application


Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User enter UCC "82482889" and Password "Navia@1234"
And User Open The App and Set The "5" PIN in Six Number

Scenario: User Check The AMO Order Page

When User Click The "AMOOrder" Market Watch List
And User Search The "Reliance" Stock
And User Add The Curent Feature Options


And User Seleck The "Buy" button
And User Click The Buy Options
And User Click The Confirm button










