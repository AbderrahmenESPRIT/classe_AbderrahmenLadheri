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
        // Images Docker : nomprenom-classe-nomProjet (remplacer "classe" par votre classe)
        IMAGE_PREFIX   = 'abderrahmenladherimove/ladheriabderrahmen-classe'
        IMAGE_NAME     = "${IMAGE_PREFIX}-gestionprojets"     // backend Spring
        FRONT_IMAGE    = "${IMAGE_PREFIX}-frontend"           // frontend Angular
        MYSQL_IMAGE    = "${IMAGE_PREFIX}-mysql"              // copie de mysql:8.0
        SONAR_IMAGE    = "${IMAGE_PREFIX}-sonarqube"          // copie de sonarqube:community
        IMAGE_TAG      = "${env.BUILD_NUMBER}"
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
                        -Dsonar.projectName=classe_AbderrahmenLadheri \
                        -Dsonar.qualitygate.wait=true \
                        -Dsonar.qualitygate.timeout=300
                    # qualitygate.wait : attend le verdict de SonarQube ;
                    # si la Quality Gate echoue -> etape rouge -> pas de Docker ni de deploiement
                '''
            }
        }

        stage('Package') {
            steps {
                sh 'mvn -B package -DskipTests'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }

        stage('Docker Build Backend') {
            steps {
                sh 'docker build -t $IMAGE_NAME:$IMAGE_TAG -t $IMAGE_NAME:latest .'
            }
        }

        stage('Docker Build Frontend') {
            steps {
                sh 'docker build -t $FRONT_IMAGE:$IMAGE_TAG -t $FRONT_IMAGE:latest frontend'
            }
        }

        stage('Docker Tag MySQL & SonarQube') {
            steps {
                sh '''
                    docker pull mysql:8.0
                    docker tag  mysql:8.0 $MYSQL_IMAGE:8.0
                    docker tag  mysql:8.0 $MYSQL_IMAGE:latest
                    docker pull sonarqube:community
                    docker tag  sonarqube:community $SONAR_IMAGE:community
                    docker tag  sonarqube:community $SONAR_IMAGE:latest
                '''
            }
        }

        stage('Docker Push') {
            steps {
                // Credential Jenkins "Username with password" : identifiant + jeton d'acces Docker Hub
                withCredentials([usernamePassword(credentialsId: 'dockerhub',
                                                  usernameVariable: 'DH_USER',
                                                  passwordVariable: 'DH_TOKEN')]) {
                    sh '''
                        echo "$DH_TOKEN" | docker login -u "$DH_USER" --password-stdin
                        docker push $IMAGE_NAME:$IMAGE_TAG
                        docker push $IMAGE_NAME:latest
                        docker push $FRONT_IMAGE:$IMAGE_TAG
                        docker push $FRONT_IMAGE:latest
                        docker push $MYSQL_IMAGE:8.0
                        docker push $MYSQL_IMAGE:latest
                        docker push $SONAR_IMAGE:community
                        docker push $SONAR_IMAGE:latest
                        docker logout
                    '''
                }
            }
        }

        stage('Deploy (Docker Compose)') {
            steps {
                sh 'docker compose up -d'
            }
        }
    }

    post {
        success { echo 'Pipeline termine avec SUCCESS' }
        failure { echo 'Echec du pipeline' }
    }
}
