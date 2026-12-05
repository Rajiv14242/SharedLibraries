def call(){
      stage('Cloning'){
           
                git branch: 'main', changelog: false, poll: false, url: 'https://github.com/Rajiv14242/Jenkins.git'
            }
        
}
