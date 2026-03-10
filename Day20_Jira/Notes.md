# Introduction to Jira

## What is Jira?
Jira is a project management and issue tracking tool by Atlassian, widely used in Agile teams.

## Key Concepts
| Term | Description |
|---|---|
| Project | A collection of issues for a product/team |
| Epic | A large body of work (feature) |
| Story | A user requirement |
| Task | A unit of work |
| Bug | A defect |
| Subtask | A smaller piece of a story/task |
| Sprint | A time-boxed iteration (1–4 weeks) |

## Jira Project Types
- **Scrum**: Sprint-based with backlog and sprint planning
- **Kanban**: Flow-based continuous delivery board

## Common Jira Workflows
```
To Do → In Progress → In Review → Done
Bug: Open → Assigned → In Progress → Fixed → Closed
```

## Creating an Issue
1. Click **Create** button
2. Select Project and Issue Type
3. Fill Title, Description, Assignee, Priority, Sprint
4. Click **Create**

## Jira Filters and JQL
JQL (Jira Query Language) example:
```
project = "MyApp" AND status = "Open" AND assignee = currentUser()
```

## SDET Role in Jira
- Create and manage bug reports
- Link test cases to stories
- Track defects through lifecycle
- Update test execution status
