Objective 
Introduction to Java inheritance, code maintenance on github Codespaces and Junit 4 for code testing.
 
Design and Architecture
Separate directories were used to house the main code (c) and the testing script (u). Additionally to keep the libraries from polluting the directories, the lib directory was created and the same idea with the class file in the bin directory. The command line will vary slightly;
 
1) javac -cp lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar -d bin c/*.java u/*.java
2) java -cp bin c.CarRunner   
3) java -cp bin:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar org.junit.runner.JUnitCore u.TestHybridVehicle
 
Notable Implementation
Separate code folders for housing production and test, use Junit4 with assert which has a similar structure to Python unittest
 
Test Strategy and Edge Cases
Strategy was to test the calculation with Junit4 to confirm correct output was being received. Edge cases to consider in the future include accounting for random or incorrect user input.
 
Summary
Learn how Java handles folder structure, in heritance and Codespaces.
