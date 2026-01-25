---

#  Hospital Management System

## Overview
The Hospital Management System (HMS) is a web-based application designed to efficiently manage hospital operations, including patients, doctors, appointments, prescriptions, inventory, and reporting. It is built on a PostgreSQL relational database and implemented as a Spring Boot application, featuring RESTful and GraphQL APIs, validation, exception handling, performance optimization, and OpenAPI documentation.

---

1.
2.
3.
4.
5.
6.
7.I used Aspect-Oriented Programming (AOP)to handle cross-cutting concerns such as logging and performance monitoring. A centralized aspect class (called Service monitor Aspect) was implemented using @Before, @After, and @Around advices to intercept critical service-layer methods. This ensures consistent logging of method execution flow and accurate measurement of execution time without polluting business logic. Although @Around isn't advised to be used with before and After 
@Around already wraps @before + @after, since:

Using all three means:

extra logs

slightly more overhead

more noise.
 Often you choose either:

@Around only
or

@Before + @After

---
##  Author
Bruce Mutsinzi
