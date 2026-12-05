def call(){
            stage('Docker push'){
            steps{
                dir('Java Pipeline Project') {

                     withCredentials([usernamePassword(credentialsId: 'rajiv9087', passwordVariable: 'dockerPassword', usernameVariable: 'dockerUsername')]) {
                         sh 'echo "$dockerPassword" | docker login -u $dockerUsername --password-stdin'
                          sh 'docker push $imageName:$imageVersion'
                          }
                   
                }
            }
        }
}