Feature: Login to Navia Application

Scenario: Navia Mobile App Login
Given User Start the Appium Server
Given User Click The Start the Appium Server
When User Click The "Allow" Notifications
And User Enter The UCC "63748379" and PassWord "Navia@123"
And User Click and Handle The OTP page
And User Open The App and Set The "5" PIN in Six Number


Scenario: User Check The Profile Page

And User Click The Account Page
And User Click The Profile button
And User Check The "Mobile No" Options in Re-Ekyc
And User Check The "Change of address" Options in Re-Ekyc
And User Check The "Nomination" Options in Re-Ekyc
And User Check The "Bank" Options in Re-Ekyc
And User Check The "Segment" Options in Re-Ekyc
And User Check The "Income Declaration" Options in Re-Ekyc
And User Check The "DIS Slip Req" Options in Re-Ekyc
And User Check The "Service Status" Options in Re-Ekyc
And User Check The "DDPI" Options in Re-Ekyc


#And User Check The "Logout" Options in Re-Ekyc