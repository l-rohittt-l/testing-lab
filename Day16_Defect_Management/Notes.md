# Defect Management

## What is a Defect?
A defect (bug) is any deviation between actual and expected behaviour of a system.

## Defect Report Fields
- **ID**: DEF_001
- **Title**: Login button not responding on Safari
- **Steps to Reproduce**: 1. Open Safari  2. Navigate to login page  3. Click Login
- **Expected**: User logs in successfully
- **Actual**: Page freezes, no response
- **Severity**: High
- **Priority**: High
- **Environment**: macOS, Safari 16, Staging
- **Attachments**: screenshot, logs

## Severity vs Priority
| Severity | Impact on functionality | Set by Tester |
|---|---|---|
| Critical | Application crash | |
| High | Major feature broken | |
| Medium | Feature works with workaround | |
| Low | Minor UI issue | |

| Priority | Order of fixing | Set by PM/BA |
|---|---|---|
| P1 | Fix immediately | |
| P2 | Fix in current sprint | |
| P3 | Fix in next release | |

## Defect Lifecycle States
`New → Assigned → Open → Fixed → Retest → Closed / Reopen / Rejected / Deferred`

## Defect Metrics
- Defect Density = Total Defects / Size of module
- Defect Removal Efficiency (DRE) = Defects found before release / Total defects
