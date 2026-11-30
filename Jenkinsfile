
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub...'
                checkout scm
            }
        }

        stage('Verify Java') {
            steps {
                echo 'Checking Java installation...'
                bat 'java -version'
                bat 'javac -version'
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Java Application...'
                bat 'javac AppTest.java'
            }
        }

        stage('Run Application') {
            steps {
                echo 'Running Java Application...'
                bat 'java AppTest'
            }
        }
    }

    post {
        success {
            echo 'SUCCESS: CI Pipeline completed successfully!'
        }

        failure {
            echo 'ERROR: CI Pipeline failed. Check Console Output.'
        }

        always {
            echo 'Jenkins Pipeline execution finished.'
        }
    }
}
