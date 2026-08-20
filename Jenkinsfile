pipeline {
    agent any
    
    triggers {
        pollSCM('H/5 * * * *')
    }
    
    environment {
        DOCKER_PATH = '/usr/local/bin/docker'
        APP_NAME = 'my-boot-app'
    }

    stages {
        stage('Maven Build') {
            tools {
                maven 'M3_HOME' 
            }
            steps {
                dir('jenkins-with-boot') {
                    sh 'mvn clean install'
                }
            }
        }

        stage('Docker Build') {
            steps {
                dir('jenkins-with-boot') {
                    script {
                        sh "export PATH=\$PATH:/usr/local/bin && ${DOCKER_PATH} build -t ${APP_NAME}:${BUILD_NUMBER} -t ${APP_NAME}:latest ."
                    }
                }
            }
        }

        stage('Deploy Local') {
            steps {
                script {
                    echo "App is Built and Tagged as ${APP_NAME}:latest"

                    sh "${DOCKER_PATH} rm -f ${APP_NAME} || true"

                    sh "${DOCKER_PATH} run -d --name ${APP_NAME} -p 8081:8080 ${APP_NAME}:latest"

                     echo "App is live at http://localhost:8081"


                }
            }
        }
    }
}




