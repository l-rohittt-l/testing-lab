# Testing Levels – Deep Dive

## Unit Testing
- Tests smallest unit of code (a method or class)
- Tools: JUnit, TestNG
- Should be fast, isolated, and repeatable
- Example: test a `calculateDiscount()` method independently

## Integration Testing
- Tests interactions between two or more modules
- Types: Top-down, Bottom-up, Big Bang
- Tools: JUnit, Mockito (for mocking dependencies)

## System Testing
- Tests the complete integrated system
- Validates end-to-end business flows
- Performed in a test environment matching production

## Acceptance Testing
- UAT (User Acceptance Testing): client validates requirements
- Alpha Testing: done by internal team before release
- Beta Testing: done by end-users before final release

## Regression Testing
- Ensures new changes have not broken existing functionality
- Automated regression suites save time
- Run after every code change/deployment

## Smoke vs Sanity
| Smoke | Sanity |
|---|---|
| Broad, shallow | Narrow, deep |
| After a new build | After a bug fix |
| Is the build stable? | Is the specific fix working? |

## Test Pyramid
```
       [E2E Tests]      ← Few, slow, expensive
      [Integration]
   [Unit Tests]         ← Many, fast, cheap
```
