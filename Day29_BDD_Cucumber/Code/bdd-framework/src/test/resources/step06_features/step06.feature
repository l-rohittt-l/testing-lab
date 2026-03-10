Feature: Step06 Tags Demo

  @smoke
  Scenario: Smoke test case
    Given smoke step runs
    Then smoke completes

  @regression
  Scenario: Regression test case
    Given regression step runs
    Then regression completes