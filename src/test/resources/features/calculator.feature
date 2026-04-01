Feature: Windows Calculator coverage

  Scenario Outline: Perform standard binary calculations
    Given the Windows Calculator is open
    When I calculate <first> "<operation>" <second>
    Then the result should be "<result>"

    Examples:
      | first | operation | second | result |
      | 2     | +         | 3      | 5      |
      | 7     | +         | 8      | 15     |
      | 99    | +         | 1      | 100    |
      | 45    | -         | 12     | 33     |
      | 80    | -         | 5      | 75     |
      | 9     | *         | 6      | 54     |
      | 12    | *         | 12     | 144    |
      | 81    | /         | 9      | 9      |
      | 144   | /         | 12     | 12     |
      | 1000  | +         | 2500   | 3500   |
      | 5000  | -         | 1250   | 3750   |
      | 125   | *         | 8      | 1000   |
      | 400   | /         | 5      | 80     |

  Scenario Outline: Perform chained calculations
    Given the Windows Calculator is open
    When I calculate the following sequence:
      | <first>  |
      | <op1>    |
      | <second> |
      | <op2>    |
      | <third>  |
    Then the result should be "<result>"

    Examples:
      | first | op1 | second | op2 | third | result |
      | 2     | +   | 3      | +   | 4     | 9      |
      | 20    | -   | 5      | -   | 3     | 12     |
      | 6     | *   | 7      | -   | 2     | 40     |
      | 100   | /   | 5      | +   | 8     | 28     |

  Scenario Outline: Support decimal calculations
    Given the Windows Calculator is open
    When I enter "<first>"
    And I press "<operation>"
    And I enter "<second>"
    And I press "="
    Then the result should be "<result>"

    Examples:
      | first | operation | second | result |
      | 2.5   | +         | 3.1    | 5.6    |
      | 10.5  | -         | 0.5    | 10     |
      | 1.2   | *         | 3      | 3.6    |
      | 7.5   | /         | 2.5    | 3      |

  Scenario Outline: Calculate percentage values
    Given the Windows Calculator is open
    When I enter "<base>"
    And I press "*"
    And I enter "<percent>"
    And I press "%"
    Then the result should be "<result>"

    Examples:
      | base | percent | result |
      | 200  | 10      | 20     |
      | 90   | 50      | 45     |

  Scenario Outline: Calculate unary functions
    Given the Windows Calculator is open
    When I enter "<value>"
    And I press "<button>"
    Then the result should be "<result>"

    Examples:
      | value | button | result |
      | 81    | sqrt   | 9      |
      | 4     | 1/x    | 0.25   |

  Scenario: Backspace removes the last digit
    Given the Windows Calculator is open
    When I enter "1234"
    And I press "backspace"
    Then the result should be "123"

  Scenario: Clear entry resets the current input
    Given the Windows Calculator is open
    When I enter "456"
    And I press "CE"
    Then the result should be "0"

  Scenario: Clear resets an in-progress calculation
    Given the Windows Calculator is open
    When I enter "45"
    And I press "+"
    And I enter "12"
    And I press "C"
    Then the result should be "0"

  Scenario: Division by zero shows an error
    Given the Windows Calculator is open
    When I enter "8"
    And I press "/"
    And I enter "0"
    And I press "="
    Then the display should contain "Cannot divide by zero"

  Scenario: Reciprocal of zero shows an error
    Given the Windows Calculator is open
    When I enter "0"
    And I press "1/x"
    Then the display should contain "Cannot divide by zero"

  Scenario: Memory store and recall returns the saved value
    Given the Windows Calculator is open
    When I enter "25"
    And I press "MS"
    And I press "C"
    And I press "MR"
    Then the result should be "25"

  Scenario: Memory add accumulates values
    Given the Windows Calculator is open
    When I enter "10"
    And I press "MS"
    And I press "C"
    And I enter "5"
    And I press "M+"
    And I press "C"
    And I press "MR"
    Then the result should be "15"

  Scenario: Memory clear removes stored values
    Given the Windows Calculator is open
    When I enter "45"
    And I press "MS"
    And I press "MC"
    And I press "MR"
    Then the result should be "0"

  Scenario: Maximum display length ignores extra digits
    Given the Windows Calculator is open
    When I enter "12345678901234567"
    And I enter "8"
    Then the result should be "12345678901234567"

  Scenario: Scientific mode supports base 10 log
    Given the Windows Calculator is open
    And the Calculator is in "Scientific Calculator" mode
    When I enter "1000"
    And I press "log"
    Then the result should be "3"
