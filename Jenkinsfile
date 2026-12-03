
pipeline {

    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'MAVEN'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'GitHub Checkout Successful'
            }
        }

        stage('Environment Check') {
            steps {
                powershell 'java -version'
                powershell 'mvn -version'
            }
        }

        stage('Build') {
            steps {
                powershell 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                powershell 'mvn test'
            }
        }

        stage('Package') {
            steps {
                powershell 'mvn package -DskipTests'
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
        }

        success {
            echo 'BUILD SUCCESS'
        }

        failure {
            echo 'BUILD FAILED'
        }
    }
}
