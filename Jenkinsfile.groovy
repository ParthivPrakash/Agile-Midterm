pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                git 'https://github.com'
            }
        }
        stage('Build') {
            steps {
                sh 'mvn clean package'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }
        stage('Containerize') {
            steps {
                sh 'docker build -t my-maven-app:${BUILD_NUMBER} .'
            }
        }
    }
}
