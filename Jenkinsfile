
pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                sh 'mvn -B clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn -B test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn -B package -DskipTests'
                archiveArtifacts artifacts: 'target/shopcalc.jar',
                                 fingerprint: true
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t shopcalc-12:${BUILD_NUMBER} .'
            }
        }

        stage('Manual Approval') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    input message: 'Approve deployment of ShopCalc?',
                          ok: 'Deploy'
                }
            }
        }

        stage('Deploy') {
            steps {
                sh '''
                    docker rm -f shopcalc-12 || true

                    docker run -d \
                      --name shopcalc-12 \
                      --restart unless-stopped \
                      -p 8012:8080 \
                      -e REG_NO=FA23-BSE-012 \
                      shopcalc-12:${BUILD_NUMBER}
                '''
            }
        }

        stage('Smoke Tests') {
            steps {
                sh '''
                    sleep 5

                    RESULT1=$(curl -fsS \
                      "http://localhost:8012/score?x=5")

                    RESULT2=$(curl -fsS \
                      "http://localhost:8012/score?x=10")

                    echo "Score for x=5: $RESULT1"
                    echo "Score for x=10: $RESULT2"

                    test "$RESULT1" = "37"
                    test "$RESULT2" = "62"
                '''
            }
        }
    }

    post {
        success {
            echo 'ShopCalc deployed successfully!'
        }
        failure {
            echo 'ShopCalc pipeline failed!'
        }
        always {
            sh 'docker image prune -f'
        }
    }
}
