# Final_Project1


Why automate this?
I automated 2 location tests, which test if the users inputs work and the cities show correct places.
Loan Calculator was also tested so that it shows the correct amount.
Currency Check test shows that currency exchange rate is calculated correctly.
All these tests are important because users will be using these pages and tools.

DifferentLocationsTest uses MyBatis with a local SQL database to provide dynamic test data.

A visual regression test is implemented using BackstopJS.
It checks the POS Buying page to ensure:
The UI layout remains consistent
Warning messages appear correctly when invalid data is entered

The project also includes API testing and API-to-UI consistency validation to ensure:
Backend CMS data matches what is displayed on the UI
Content changes do not break the frontend