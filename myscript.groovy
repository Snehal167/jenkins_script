pipeline {
    agent any

    stages {
        stage('pull') {
            steps {
                git 'https://github.com/Snehal167/VivasStaticWebsite.git'
            }
        }
        stage('Build') {
            steps {
                echo 'Building..'
            }
        }
        stage('Test') {
            steps {
                echo 'Testing..'
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying....'
            }
        }
    }
}