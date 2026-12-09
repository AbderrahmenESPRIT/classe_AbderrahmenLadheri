pipeline {
    agent any

    // Outils configures dans Administrer Jenkins > Tools (Atelier 3)
    tools {
        jdk   'JAVA_HOME'
        maven 'M2_HOME'
    }

    environment {
        SONAR_HOST_URL = 'http://localhost:9000'
        // Credential Jenkins de type "Secret text" contenant le jeton SonarQube
        SONAR_TOKEN    = credentials('sonar-token')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Clean & Compile') {
            steps {
                sh 'mvn -B clean compile'
            }
        }

        stage('Tests unitaires') {
            steps {
                sh 'mvn -B test'
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube') {
            steps {
                sh '''
                    mvn -B verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                        -Dsonar.host.url=$SONAR_HOST_URL \
                        -Dsonar.token=$SONAR_TOKEN \
                        -Dsonar.projectKey=classe_AbderrahmenLadheri \
                        -Dsonar.projectName=classe_AbderrahmenLadheri
                '''
            }
        }

        stage('Package') {
            steps {
                sh 'mvn -B package -DskipTests'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }

    post {
        success { echo 'Pipeline termine avec SUCCESS' }
        failure { echo 'Echec du pipeline' }
    }
}
