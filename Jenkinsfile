pipeline {
    agent any

    parameters {
        choice(name: 'Suite_file', choices: ['FT', 'II'], description: 'Select suite file')
        string(name: 'UN', defaultValue: 'Admin', description: 'Enter username')
        password(name: 'PSWD', defaultValue: 'admin123', description: 'Enter password')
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
                        string(name: 'Suite_file', value: params.Suite_file),
                        string(name: 'UN', value: params.UN),
                        password(name: 'PSWD', value: params.PSWD)
                    ]
                }
            }
        }

        stage('Framework_RT') {
            steps {
                script {
                    build job: 'OrangeHRM_IT',
                    parameters: [
                        string(name: 'Suite_file', value: params.Suite_file),
                        string(name: 'UN', value: params.UN),
                        password(name: 'PSWD', value: params.PSWD)
                    ]
                }
            }
        }
    }
}