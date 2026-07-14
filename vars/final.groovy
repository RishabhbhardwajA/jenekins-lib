def call(){
  sh '''
                docker stop notes-app || true
                docker rm notes-app || true
                
                docker compose up -d --build
                '''
}
