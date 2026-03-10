# Git – Version Control

## What is Git?
Git is a distributed version control system. Every developer has a full copy of the repository.

## Core Concepts
| Term | Meaning |
|---|---|
| Repository | Project folder tracked by Git |
| Commit | A snapshot of changes |
| Branch | An independent line of development |
| Merge | Combining branches |
| Remote | Repository hosted online (GitHub, GitLab) |

## Essential Git Commands
```bash
# Initialise a new repo
git init

# Clone an existing repo
git clone https://github.com/user/repo.git

# Check status
git status

# Stage files
git add filename.java
git add .

# Commit staged changes
git commit -m "Add login test"

# Push to remote
git push origin main

# Pull latest changes
git pull origin main

# Create and switch to a new branch
git checkout -b feature/login-tests

# Merge branch into main
git checkout main
git merge feature/login-tests

# View commit history
git log --oneline
```

## Git Branching Strategy
```
main       ──●──●──────────●── (production)
              |            |
develop    ──●──●──●───────●── (integration)
                   |
feature    ────────●──●──● (individual feature)
```

## Jenkins + Git Integration
1. Install Git plugin in Jenkins
2. In job configuration → Source Code Management → Git
3. Enter repository URL and branch
4. Add credentials if private repo
5. Trigger: Poll SCM `H/5 * * * *` or Webhook
