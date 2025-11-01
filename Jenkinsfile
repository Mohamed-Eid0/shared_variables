@Library('jenkins-shared-lib') _

node('Maven') {

    def mvnHome = tool name: 'Maven-3.8.9'
    def IMG = "eido00/shared-lib-jenkins"
    def TAG = env.BUILD_NUMBER

    try {

        stage('Checkout') {
            git branch: 'main', url: 'https://github.com/Mohamed-Eid0/java'
        }

        stage('Build') {
            bat "${mvnHome}\\bin\\mvn clean package"
        }

        stage('Docker Build') {
            dockerBuild(IMG, TAG)
        }

        stage('Docker Login') {
            dockerLogin("eido00", "dockerhub-pass")
        }

        stage('Docker Push') {
            dockerPush(IMG, TAG)
        }

        stage('Deploy') {
            dockerDeploy(IMG, TAG)
        }

        echo "✅ Pipeline finished successfully!"

    } catch (err) {
        echo "❌ Pipeline failed! Reason: ${err}"
        currentBuild.result = 'FAILURE'
        throw err

    } finally {
        echo "🧹 Cleaning workspace..."
        cleanWs()
    }
}
