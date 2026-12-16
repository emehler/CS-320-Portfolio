# CS 320: Software Test, Automation, and Quality Assurance Portfolio

This repository showcases my work from **CS 320: Software Test, Automation, and Quality Assurance** at Southern New Hampshire University (SNHU). Together, these artifacts demonstrate unit test development in Java using JUnit 5, requirement-based testing strategies, code coverage evaluation, and software quality principles.

## Repository Contents
* **Project One Contact Service (`Contact.java`, `ContactService.java`, `ContactTest.java`, `ContactServiceTest.java`):** In-memory Java back-end service and JUnit 5 unit test suite verifying field constraints, unique contact storage, updates, deletions, and exception handling.
* **Project Two Summary and Reflections Report (`CS320_ProjectTwo_EvaMehler.docx`):** A comprehensive report analyzing my testing approach across the mobile application services, code coverage results, testing techniques, and software quality mindset.

---

## Course Reflection

### How can I ensure that my code, program, or software is functional and secure?
Ensuring software is both functional and secure starts with combining defensive coding practices with thorough, automated testing. On the functional side, I verify every requirement through JUnit 5 unit tests that cover normal inputs, boundary values, and invalid inputs, confirming that both expected behaviors and failure paths work as intended (García, 2017). Checking statement and branch coverage with tools like EclEmma helps pinpoint untested conditional paths, while running regression tests after edits prevents new changes from breaking working code (Myers et al., 2011). On the security side, I enforce strict input validation directly inside constructors and mutator methods so bad data never enters the system. In `Contact.java`, for example, fields are checked against null values, maximum character limits, and a numeric regular expression for the 10-digit phone number, while `contactId` is marked `final` so it cannot be altered after creation. Throwing explicit `IllegalArgumentException` errors on invalid inputs or duplicate IDs protects application state from silent corruption, and pairing these unit checks with automated continuous integration pipelines keeps defects from reaching production.

### How do I interpret user needs and incorporate them into a program?
I interpret user needs by breaking project specifications down into a clear checklist of functional rules, data constraints, and edge cases before writing code. Each requirement maps directly to specific class attributes, validation logic, and test assertions so nothing is left to guesswork. For the Grand Strand Systems contact service, translating the customer specifications meant enforcing exact character limits (10 characters for ID, first name, and last name; 30 characters for address; and exactly 10 digits for phone numbers) alongside in-memory add, delete, and update operations keyed by unique ID. Writing black-box tests through equivalence partitioning and boundary value analysis directly from those specifications keeps my focus on how the software should behave for the end user rather than simply testing the assumptions I had while coding (Myers et al., 2011).

### How do I approach designing software?
My approach to software design starts with planning structure and interactions before writing syntax. Mapping classes, attributes, methods, and relationships with UML diagrams helps clarify how components fit together and keeps responsibilities cleanly separated. In Project One, the domain class (`Contact`) handles data encapsulation and field-level validation, while the service class (`ContactService`) manages the `HashMap` collection for fast O(1) lookups, additions, updates, and deletions. I also design for testability and maintainability from the start by writing modular methods with descriptive names, adding concise comments to document business rules, isolating unit tests with `@BeforeEach` setup fixtures, and refactoring duplicated logic early to avoid technical debt (García, 2017; Martin, 2008).

---

## References
García, B. (2017). *Mastering software testing with JUnit 5: Comprehensive guide to develop high quality Java applications*. Packt Publishing.

Martin, R. C. (2008). *Clean code: A handbook of agile software craftsmanship*. Prentice Hall.

Myers, G. J., Sandler, C., & Badgett, T. (2011). *The art of software testing* (3rd ed.). John Wiley & Sons.
