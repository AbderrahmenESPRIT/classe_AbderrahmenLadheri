pipeline {
    agent any

    // Noms des outils configures dans Administrer Jenkins > Tools (Atelier 3)
    tools {
        jdk   'JAVA_HOME'
        maven 'M2_HOME'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/AbderrahmenESPRIT/gestion-projets-backend.git'
            }
        }

        stage('Compile') {
            steps {
                sh 'mvn -B clean compile'
            }
        }
    }

    post {
        success { echo 'Compilation reussie : SUCCESS' }
        failure { echo 'Echec du pipeline' }
    }
}
