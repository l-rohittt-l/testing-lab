# Jenkins – CI/CD

## What is Jenkins?
Jenkins is an open-source automation server for building, testing, and deploying applications continuously.

## Key Concepts
| Term | Meaning |
|---|---|
| Job/Project | A task configured in Jenkins |
| Build | One execution of a job |
| Pipeline | A sequence of stages as code (Jenkinsfile) |
| Plugin | Extension to add features |
| Node/Agent | Machine that runs builds |
| Workspace | Directory where build runs |

## Jenkins Setup Steps
1. Install Jenkins (WAR file or installer)
2. Install Java 11+ on the machine
3. Run: `java -jar jenkins.war --httpPort=8080`
4. Open `http://localhost:8080`
5. Install recommended plugins
6. Create admin user

## Creating a Freestyle Job
1. New Item → Freestyle project
2. Source Code Management → Git → Enter repo URL
3. Build Triggers → Poll SCM: `H/5 * * * *`
4. Build → Add build step → Invoke top-level Maven targets: `clean test`
5. Post-build → Email notification

## Declarative Pipeline (Jenkinsfile)
```groovy
pipeline {
    agent any
    tools { maven 'Maven3' }
    stages {
        stage('Checkout') {
            steps { git branch: 'main', url: 'https://github.com/user/repo.git' }
        }
        stage('Build') {
            steps { sh 'mvn clean compile' }
        }
        stage('Test') {
            steps { sh 'mvn test' }
        }
        stage('Report') {
            steps { publishHTML(target: [reportDir: 'target/surefire-reports', reportFiles: 'index.html']) }
        }
    }
    post {
        always { emailext body: 'Build ${BUILD_STATUS}', to: 'team@company.com', subject: 'Build Result' }
    }
}
```

## Git + Jenkins Integration
1. Install Git and GitHub plugins in Jenkins
2. Configure Global Tool → Git path
3. In job → SCM → Git → URL + credentials
4. Enable GitHub webhook: `http://jenkins-server/github-webhook/`
