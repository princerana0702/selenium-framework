pipeline {
    agent any

    // Jenkins > Manage Jenkins > Tools me inhi naamo se JDK aur Maven add karo
    tools {
        jdk   'JDK21'
        maven 'Maven3'
    }

    parameters {
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Kaunsa browser?')
        booleanParam(name: 'HEADLESS', defaultValue: true, description: 'Headless mode me chalao')
    }

    // CI: har push par build (GitHub webhook) + raat ko nightly run
    triggers {
        
        cron('H 2 * * *')
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '20'))
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                script {
                    if (isUnix()) { sh 'mvn clean compile -DskipTests' }
                    else          { bat 'mvn clean compile -DskipTests' }
                }
            }
        }

        stage('Run Tests') {
            steps {
                script {
                    def cmd = "mvn test -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS}"
                    if (isUnix()) { sh cmd } else { bat cmd }
                }
            }
        }
    }

    post {
        always {
            // TestNG results (Jenkins ke test trend graph ke liye)
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'

            // Allure report generate (Allure Jenkins Plugin chahiye)
            allure([
                includeProperties: false,
                reportBuildPolicy: 'ALWAYS',
                results: [[path: 'target/allure-results']]
            ])
        }
        success {
            echo 'Sab tests pass ho gaye!'
        }
        unstable {
            echo 'Kuch tests fail hue - Allure report check karo.'
        }
        failure {
            echo 'Build fail hua - console log dekho.'
        }
    }
}
