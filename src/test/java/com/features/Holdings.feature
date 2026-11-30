Feature: Check Holdings in Navia Application


@openPosition
Scenario: Verify Holdings in navia mobile 
Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User click Position and Holding "JPPOWER"

@closedPosition
Scenario: Verify Holdings in navia mobile 
Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User click Position and check closed Position for "IDEA" and check

@OpenedandclosedPosition
Scenario: Verify Holdings in navia mobile 
Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User click Position then check opened and closed Position for "IDEA" and check


@holdingCalculation
Scenario: Verify Holdings in navia mobile 
Given User Start the Appium Server
When User Click Login
And User enter UCC "81228619" and Password "Kutti@281997"
#And User enter UCC "63832650" and Password "Navia@24"
And User Click Login button
And User click holding and Calcuate Current Today ,PL,Investment,Yesterday PL and Today PL for "JPPOWER"

