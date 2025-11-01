@Library('jenkins-shared-lib') _

pipeline {
    agent { label 'Maven' }
    tools { maven 'Maven-3.8.9' }

    environment {
        IMG = "eido00/shared-lib-jenkins"
        TAG = "${BUILD_NUMBER}"
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/Mohamed-Eid0/java'
            }
        }

        stage('Build') {
            steps {
                sh "mvn clean package"
            }
        }

        stage('Docker Build') {
            steps {
                dockerBuild(IMG, TAG)
            }
        }

        stage('Docker Login') {
            steps {
                dockerLogin("eido00", "dockerhub-pass")
            }
        }

        stage('Docker Push') {
            steps {
                dockerPush(IMG, TAG)
            }
        }

        stage('Deploy') {
            steps {
                dockerDeploy(IMG, TAG)
            }
        }
    }
}
