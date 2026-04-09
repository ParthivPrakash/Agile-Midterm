pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build') {
            steps { bat 'mvn clean package' }
        }
        stage('Test') {
            steps { bat 'mvn test' }
        }
        stage('Containerize') {
            steps { bat 'docker build -t logic-app:%BUILD_NUMBER% .' }
        }
    }
}
