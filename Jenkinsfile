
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
                script {
                    def ps = 'C:\\Windows\\System32\\WindowsPowerShell\\v1.0\\powershell.exe'

                    bat "\"${ps}\" -NoProfile -Command \"java -version\""
                    bat "\"${ps}\" -NoProfile -Command \"mvn -version\""
                }
            }
        }
    }
}
