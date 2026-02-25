Feature: OrangeHRM LoginPage
Background:
 Given Admin is on login Page

Scenario: Login with valid Credentials

When Admin entre Correct username "Admin" and correct password "admin123"
Then Admin is directed to the home page that contains message "Dashboard"

Scenario: Login ith Invalid credentials 
 
 When Admin enter incorrect username "Testauto" and incorrect password "adminadmin"
 Then Admin is still on login Page that contains message "Invalid credentials"
 





