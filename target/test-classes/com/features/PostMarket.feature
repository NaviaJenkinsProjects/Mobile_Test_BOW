Feature: Login to Navia Application


Scenario: Navia Mobile App Login

Given User Start the Appium Server
When User Click Login
#And User enter UCC "81228619" and Password "Kutti@281997"
And User enter UCC "63832650" and Password "Navia@25"
And User Click Login button
And User Click Account  and Add Funds
And User Search "NIFTY" and click Futures
And User Click Add "NIFTY25MARFUT" and clear Search box
And User Click "NSE" i icon and check F&O 
And User Set Alert , Select Greater than and High , enter amount and Save
And User Set Alert, Select Less , enter amount and save
And User Delete Future Scrip
And User click search button and user search terms "IDEA"
And User add Scrip	
And User Click Added Scrip Chart and check the One minute , One hour and Day Fluctuation
And User Click BSE SenSex
And User Select Nifty50 and Open Chart
And User Click Added Scrip Chart and check the One minute , One hour and Day Fluctuation for BSE Sensex
And User Select S&P BSE SENSEX and Open Chart
And User Click Added Scrip Chart and check the One minute , One hour and Day Fluctuation for BSE Sensex


