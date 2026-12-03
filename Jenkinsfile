
pipeline {

    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'MAVEN'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'GitHub source code checkout successful'
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Spring Boot application'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing JUnit test cases'
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Creating executable JAR'
                bat 'mvn package -DskipTests'
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar',
                    fingerprint: true
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                testResults: 'target/surefire-reports/*.xml'

            echo 'Jenkins pipeline execution completed'
        }

        success {
            echo 'Spring Boot build successful'
        }

        failure {
            echo 'Spring Boot build failed'
        }
    }
}
