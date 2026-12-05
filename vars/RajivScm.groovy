def call(){
      stage('Cloning'){
            steps{
                git branch: 'main', changelog: false, poll: false, url: 'https://github.com/Rajiv14242/Jenkins.git'
            }
        }
}
