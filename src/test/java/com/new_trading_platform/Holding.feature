Feature: Login to Navia Application

Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "63748379" and PassWord "Navia@123"
And User Click and Handle The OTP page
And User Open The App and Set The "5" PIN in Six Number

Scenario: User buy any Stock
When User Click The POSITION Page
And User Click The Holding Option

    And Verify Adding All Stock Investment Value is Equal to Investment Value
    And Verify Adding All Stock Current Value is Equal to Current Value
    And Verify Adding All Stock P/L Value is Equal to P/L
    And Verify Adding All Stock Today P/L Value is Equal to Today P/L Value
    And Verify The All Stock Average Price Value Check
    And Verify The All Stock Current Value Check
    And Verify The All Stock P/L Value Check
    And Verify The All Stock Todays P/L Value Check
    And Verify The All Stock Info Percentage Value Check






