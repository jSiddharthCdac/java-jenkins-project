pipeline {
    agent any
    
    tools {
        maven 'Maven' // Make sure you have Maven configured in Jenkins
        jdk 'JDK8'    // Make sure you have JDK 8 configured in Jenkins
    }
    
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/jSiddharthCdac/java-jenkins-project.git'
                // Update the URL to your actual repository
            }
        }
        
        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }
        
        stage('Test') {
            steps {
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        
        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }
        
        stage('Archive Artifacts') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
        
        stage('Execute with Sample Input') {
            steps {
                script {
                    // Test the application with automated input
                    sh '''
                        echo -e "1\\nHello from Jenkins!\\n3" | java -jar target/java-jenkins-project-1.0-SNAPSHOT.jar
                    '''
                    
                    // Test command execution (safe command)
                    sh '''
                        echo -e "2\\necho 'Hello from command'\\n3" | java -jar target/java-jenkins-project-1.0-SNAPSHOT.jar
                    '''
                    
                    // Test with system info command (platform independent)
                    sh '''
                        echo -e "2\\njava -version\\n3" | java -jar target/java-jenkins-project-1.0-SNAPSHOT.jar
                    '''
                }
            }
        }
    }
    
    post {
        always {
            cleanWs()
        }
        success {
            echo 'Build successful!'
        }
        failure {
            echo 'Build failed!'
        }
    }
}
