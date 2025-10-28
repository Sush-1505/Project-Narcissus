Feature:
Test the login Feature of HRM

Scenario:
Verify the login details

Given Browser is opened and url is launched
When user enter correct username
And user enter correct password
Then user must logged in


Scenario:
Parmeterisation Practice
Given I have list of fruits:

|Banana|
|Mango|
|Orange|
|Apple|
|Kivi|

Scenario:
Parameterisation with Map

Given I have list of fruits with quantity:

|Banana|10|
|Mango|20|
|Orange|30|
|Apple|40|
|Kivi|50|
