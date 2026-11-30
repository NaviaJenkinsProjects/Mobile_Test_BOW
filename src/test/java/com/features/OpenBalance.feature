Feature: Login to Navia Application


Scenario: Navia Mobile App Login

Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User Click Account and Check Opening Balance 
