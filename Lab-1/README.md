We created two interfaces Electric and Gasoline and then made a Hybrid interface that incorporated both.

The main folder Lab-1 house the following JAVA files - (c) main code, (u) testing code, (lib) libraries, (bin) class files. The files will need to be compiled

(a) javac -cp lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar -d bin c/*.java u/*.java
then run the main code CarRunner to show the mileage efficiency of a hybrid vehicle on gas or electric

(b)java -cp bin c.CarRunner 
then run the Junit4 test framework to confirm code is working as written

(c) java -cp bin:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar org.junit.runner.JUnitCore u.TestHybridVehicle

## Tech stack

- Java: version not pinned in the project (compiled manually with `javac`)
- JUnit: 4.13.2
- Hamcrest Core: 1.3
- Build/test tooling: manual `javac`/`java` commands; Maven not used

## Architecture

![Lab 1 architecture](architecture.svg)