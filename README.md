\# Selenium Automation Testing – Scenario-Based Assessment



\## Project Overview



This project contains solutions for 10 scenario-based Selenium Automation Testing questions based on an HCL-style assessment pattern.



The project demonstrates practical automation testing concepts using Java, Selenium WebDriver, TestNG and Maven.



\## Technologies Used



\- Java 23

\- Selenium WebDriver 4.39.0

\- TestNG 7.11.0

\- Maven 3.10.2

\- Chrome, Firefox and Edge WebDrivers



\## Assessment Questions



| Question | Topic |

|---|---|

| Q1 | Dynamic Web Element Identification and Locator Strategy |

| Q2 | Synchronization and Wait Mechanisms |

| Q3 | Multiple Windows, Frames and Alerts |

| Q4 | Complex Web Forms and User Interactions |

| Q5 | Dynamic Web Tables |

| Q6 | TestNG Configuration and Data-Driven Testing |

| Q7 | Page Object Model Framework |

| Q8 | Failure Handling, Screenshots and Listeners |

| Q9 | Cross-Browser Testing and Parallel Execution |

| Q10 | AI Integration and Self-Healing |



\## Project Structure



```text

src/test/java/com/sarayu/assessment/

├── q1/

├── q2/

├── q3/

├── q4/

├── q5/

├── q6/

├── q7/

├── q8/

├── q9/

└── q10/



src/test/resources/

└── testng.xml

```



\## How to Compile



```bash

mvn clean test-compile

```



\## How to Run



```bash

mvn test

```



Cross-browser suite:



```bash

mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml

```



\## Note



The assessment scenarios do not provide actual application URLs or HTML locators. Replace the sample URLs, element locators and test data with the values from the application under test before executing browser-based scenarios.



\## Author



Sarayu E  

B.Tech – Computer Science and Business Systems  

V.S.B. Engineering College, Karurs

