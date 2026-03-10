# Test Planning and Test Case Design

## Test Plan Components
1. **Scope** – what is included/excluded
2. **Approach** – testing strategy and techniques
3. **Resources** – team, tools, environments
4. **Schedule** – milestones and deadlines
5. **Entry/Exit Criteria** – when to start/stop testing
6. **Risk Analysis** – potential issues

## Test Case Template
| Field | Description |
|---|---|
| Test Case ID | TC_001 |
| Title | Verify login with valid credentials |
| Precondition | User is on the login page |
| Steps | 1. Enter username  2. Enter password  3. Click Login |
| Expected Result | User is redirected to the dashboard |
| Actual Result | (filled during execution) |
| Status | Pass / Fail |

## Design Techniques

### Equivalence Partitioning
Divide inputs into valid and invalid partitions.
Example (age field):
- Invalid: < 0, > 120
- Valid: 1–120

### Boundary Value Analysis
Test at and just beyond boundaries.
Example (age 1–100):
- Test: 0, 1, 2, 99, 100, 101

### Decision Table Testing
Map combinations of conditions to actions/results.

## Defect Lifecycle
```
New → Assigned → Open → Fixed → Retest → Closed
                              ↓
                           Reopen (if still failing)
```
