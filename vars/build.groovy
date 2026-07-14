def call(String name){
                echo "apna kya lena dena"
                sh "whoami"
                sh "docker build -t ${name} ."

}
