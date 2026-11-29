# Test Plan: University Student Portal - Course Registration Module

## 1. Introduction

This plan describes how the Course Registration module of the University
Student Portal will be tested.

## 2. Objectives

-   Verify that a logged-in student can add an open course when seats
    are available.
-   Verify that the system rejects a full course.
-   Verify that a student cannot register for more than 6 courses in a
    semester.
-   Verify that the system prevents duplicate course registration.
-   Verify that a student can drop a registered course before the drop
    deadline.

## 3. Scope

**In scope:** adding courses, course seat availability, the 6-course
limit, duplicate registration prevention, and dropping a course before
or after the deadline.

**Out of scope:** student login functionality, fee payment, timetable
generation, course content, and performance testing.

## 4. Requirements to be Tested

  -----------------------------------------------------------------------
  ID                                  Requirement
  ----------------------------------- -----------------------------------
  REQ-01                              A logged-in student can add a
                                      course that is open and has seats
                                      available.

  REQ-02                              The system shall not allow adding a
                                      course that is full.

  REQ-03                              The system shall not allow a
                                      student to register for more than 6
                                      courses in a semester.

  REQ-04                              The system shall not allow adding
                                      the same course twice.

  REQ-05                              A student can drop a registered
                                      course before the drop deadline.
  -----------------------------------------------------------------------

## 5. Test Approach

-   Manual testing using the test cases written in the spreadsheet.
-   Both positive and negative test cases will be used.
-   Boundary testing will check registration of the 6th and 7th courses.
-   Defects will be recorded in GitHub Issues.
-   Tests will be planned and designed in this lab; execution results
    will be filled in when testing is performed.

## 6. Test Environment

-   Windows laptop with the latest Google Chrome.
-   Test version of the University Student Portal, not the live site.
-   Test student account: Student ID S1001.
-   Test semester with course records configured for open, closed, full,
    and available-seat conditions.
-   Test data includes registered-course counts and a configured course
    drop deadline.

## 7. Roles

  -----------------------------------------------------------------------
  Role                    Name                    Responsibility
  ----------------------- ----------------------- -----------------------
  Test Lead               (your name)             Prepares the plan and
                                                  reviews test results.

  Tester                  (your name)             Prepares and runs the
                                                  test cases and records
                                                  results.
  -----------------------------------------------------------------------

## 8. Schedule

  Activity                                    Day
  ------------------------------------------- ------------
  Review requirements and prepare test plan   Day 1
  Write test cases and prepare RTM            Day 2
  Review test cases and RTM                   Day 3
  Run test cases                              Day 4 to 5
  Report results and defects                  Day 6

## 9. Entry and Exit Criteria

**Entry:** requirements are approved, the test site is available, the
test student account is created, and course test data is configured.

**Exit:** all planned test cases have been run, no open High priority
defects remain, and every requirement has at least one test case.

## 10. Risks

  -----------------------------------------------------------------------
  Risk                                What we will do
  ----------------------------------- -----------------------------------
  Test site is not available          Ask the developers for a backup
                                      test server.

  Course seat counts or registration  Confirm and reset the test data
  records are incorrect               before testing.

  Drop deadline is not configured     Confirm the deadline with the
  correctly                           project team before testing.

  Requirements change                 Update the test cases and the RTM.
  -----------------------------------------------------------------------

## 11. Deliverables

Test plan, test cases spreadsheet, Requirements Traceability Matrix
(RTM), test execution results, and defect list.
