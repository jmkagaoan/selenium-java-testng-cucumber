This is a sample project for Selenium - TestNG - BDD Framework in Java I made in 2020.

### Prerequisites
This project was made using eclipse but I'm sure you can find the equivalent plugins in your IDE of choice
1. **Eclipse Oxygen** => https://www.ntu.edu.sg/home/ehchua/programming/howto/EclipseJava_HowTo.html
2. **JDK 1.8 ++** => https://www3.ntu.edu.sg/home/ehchua/programming/howto/JDK_HowTo.html
3. **Maven in Eclipse** => https://www.toolsqa.com/java/maven/how-to-install-maven-eclipse-ide/
4. **Cucumber Eclipse Plugin, TestNG for Eclipse** both in Eclipse Marketplace
5. **Git or SourceTree** => https://www.atlassian.com/git/tutorials/install-git

### Getting Started
1. Clone the repo
2. Open the repo in your IDE
3. Run mvn clean install in project root.

### Entry Point
* You can go to /src/test/resources and run any of the xml files as TestNG Suite.
* Alternatively, you can navigate to com.testng.test_runners and run any of the test runners as TestNG Test
* The scenarios that will be run depends on the tags that is indicated in the cucumber options in the runners.

![EntryPoint.PNG](img/EntryPoint.PNG)
* * * 

## **Framework Overview**

### Tech Stack
* Programming Language - **Java**
* Test Automation Framework- **Selenium**
* Build Automation - **Maven**
* Test Framework - **TestNG**
* BDD - **Cucumber**
* Page Object Model - **Selenium Page Factories**
* Report - **Extent Report**
* Test Parallellization
	+ **Maven Surefire Plugin**  - this is not implemented as the need did not require it but this can be easily implemented by a few lines of code
	+ **TestNG thru xml runners** - scaling horizontally and vertically.
* Dependency Injection - **cucumber picocontainer**

### Notable Framework Details
#### Folder Structure
* com.testng.helpers
	+ CucumberHelper - contains the before and after cucumber hooks which runs after every scenario
	+ UserAction - encapsulates User Actions for making the code cleaner and for tests to be more reliable
* com.testng.page_factories -  POM
* com.testng.step_definitions - step definitions
* com.testng.test_data - test data objects
* com.testng.test_runners - contains test runners that can be called from TestNG xml runners. Allows horizontal scaling
* com.testng.utils
	+ World - Dependency Injection Class
	+ RunSettings - contains static variables that are used accross the whole run. These are not expected to change or only set once by the runners.
* /src/test/resources - contains the web drivers and the testNG xml runners. The xml runners can be configured to allow scaling vertically and horizontally.
* config - contains Extent Report config file
* target - where cucumber reports and screenshots are generated. screenshots are attached to the report generated corresponding to the scenario it is applicable to.
* /src/test/features - where all the feature files are located


![ProjectFolderStructure.PNG](img/ProjectFolderStructure.PNG)
* * *

#### Reporting
* Reporting is thru Extent Report and will be generated in the target/cucumber-reports.
* It will list down all the features, scenarios and steps that were run, the summary of the statistics  and screenshots for the failure will be attached at the bottom of the scenario.

![ReportSample.PNG](img/ReportSample.PNG)
### Improvements to implement if given more time
* Encrypt passwords
* Advanced logging - easier debugging especially when run from the pipeline.
* Emailing of reports (because I'm lazy! =). But seriously though, allows remote running and can send reports to stakeholders)
* Custom Asserts - to allow tests to continue when failure is not critical

** End ~ Thank you! **