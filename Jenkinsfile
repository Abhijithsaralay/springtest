pipeline {

    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'MAVEN'
    }

    stages {

        stage('Checkout') {

            steps {

                git branch: 'main',
                    url: 'https://github.com/Abhijithsaralay/employee-management.git'

            }
        }

        stage('Build') {

            steps {

                echo 'Building Spring Boot Application'

                bat 'mvn clean compile'

            }
        }

        stage('Test') {

            steps {

                echo 'Executing Unit Tests'

                bat 'mvn test'

            }
        }

        stage('Package') {

            steps {

                echo 'Generating JAR File'

                bat 'mvn clean package -DskipTests'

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

        success {

            echo 'Spring Boot Application Build Successful'

        }

        failure {

            echo 'Spring Boot Application Build Failed'

        }

        always {

            echo 'Jenkins Pipeline Execution Completed'

        }
    }
}
