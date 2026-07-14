def call(String name, String tag, String id){
  echo "This is pushing the image to Docker Hub"
                withCredentials([usernamePassword(
                    credentialsId: "${id}",
                    passwordVariable: 'dockerHubPass',
                    usernameVariable: 'dockerHubUser'
                )]) {
                    sh "docker login -u ${env.dockerHubUser} -p ${env.dockerHubPass}"
                    sh "docker tag ${name} ${env.dockerHubUser}/${name}:${tag}"
                    sh "docker push ${env.dockerHubUser}/${name}:${tag}"
                }
}
