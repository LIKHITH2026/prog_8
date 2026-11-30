pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                checkout scm // Fixed typo from 'chechout' to 'checkout'
            }
        }
        stage('Build') {
            steps {
                echo 'Compiling Java Application...'
                bat 'javac AppTest.java' // Adjusted to compile your test file
            }
        }
        stage('Run Application') {
            steps {
                echo 'Running Java Test Application...'
                bat 'java AppTest' // Adjusted to run AppTest (relying on current directory by default)
            }
        }
    }
    post {
        success {
            echo 'CI Pipeline completed successfully'
        }
        failure {
            echo 'CI Pipeline failed'
        }
    }
}
