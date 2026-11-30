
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
                bat 'javac App.java AppTest.java'
            }
        }

        stage('Run Application') {
            steps {
                echo 'Running Java Application...'
                bat 'java App'

                echo 'Running Java Test Application...'
                bat 'java AppTest'
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline completed successfully'
            echo 'SUCCESS: All Java tests passed!'
        }

        failure {
            echo 'CI Pipeline failed'
            echo 'ERROR: Check Console Output.'
        }

        always {
            echo 'Jenkins Pipeline execution finished.'
        }
    }
}

