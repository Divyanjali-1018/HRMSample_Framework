pipeline {
    agent any

    parameters {
        choice(name: 'Suite_file', choices: ['FT', 'II'], description: 'Select suite file')
        choice(name: 'UN', choices: ['Admin'], description: 'Enter username')
        choice(name: 'PSWD', choices: ['admin123'], description: 'Enter password')
    }
    triggers {
        pollSCM('* * * * *')
    }

    stages {
        stage('OrangeHRM_FT') {
            steps {
                script {
                    build job: 'OrangeHRM_IT',
                    parameters: [
                        choice(name: 'Suite_file', value: params.Suite_file),
                        choice(name: 'UN', value: params.UN),
                        choice(name: 'PSWD', value: params.PSWD)
                    ]
                }
            }
        }

        stage('Framework_RT') {
            steps {
                script {
                    build job: 'OrangeHRM_IT',
                    parameters: [
                        choice(name: 'Suite_file', value: params.Suite_file),
                        choice(name: 'UN', value: params.UN),
                        choice(name: 'PSWD', value: params.PSWD)
                    ]
                }
            }
        }
    }
}