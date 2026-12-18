pipeline {
    agent any

    tools {
        maven 'Maven-3.9'
        jdk 'JDK-21'
    }

    environment {
        APP_NAME = 'spring-boot-app'
        JAR_PATH = 'target/*.jar'
    }

    stages {
        stage('Build') {
            steps {
                echo 'Building...'
                sh 'mvn clean compile'
            }
        }
        stage('Test') {
            steps {
                echo 'Testing...'
                sh 'mvn test'
            }
            post {
                always {
                    // Publishes JUnit test reports in Jenkins
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying...'
                sh 'mvn package -DskipTests'
            }
        }
    }

    post {
        success {
            echo 'Build and packaging succeeded!'
        }
        failure {
            echo 'Pipeline failed. Check console logs.'
        }
    }
}