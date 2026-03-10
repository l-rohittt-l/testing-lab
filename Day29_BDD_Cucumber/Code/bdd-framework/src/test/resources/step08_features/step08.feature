Feature: Step08 Scenario Outline Demo

  Scenario Outline: Addition test
    Given I have numbers <a> and <b>
    Then result should be <sum>

    Examples:
      | a | b | sum |
      | 2 | 3 | 5   |
      | 4 | 5 | 9   |
      | 1 | 6 | 7   |