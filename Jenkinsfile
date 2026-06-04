pipeline {
    agent any

    options {
        timestamps()
        ansiColor('xterm')
    }

    environment {
        BASE_URL = 'http://jupiter.cloud.planittesting.com'
        HEADLESS = 'true'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Install Playwright Browsers') {
            steps {
                sh 'mvn -B -DskipTests exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"'
            }
        }

        stage('Run Tests') {
            steps {
                sh 'mvn -B clean test -DbaseUrl=${BASE_URL} -Dheadless=${HEADLESS}'
            }
        }
    }

    post {
        always {
            junit testResults: 'target/cucumber-report/cucumber.xml', allowEmptyResults: true
            archiveArtifacts artifacts: 'target/cucumber-report/**,target/screenshots/**', allowEmptyArchive: true
        }
    }
}

