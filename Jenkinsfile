pipeline {

   agent any
   stages{
      stage('Build'){
      steps{
      echo 'Building Spring Boot Application...'
      bat 'mvnw.cmd clean compile'
      }
      }

      stage('Test'){
      steps{
      echo 'Running Unit tests....'
      bat 'mvnw.cmd test'
      }
      }

      stage('Package'){
      steps{
      echo 'Packaging Spring boot application...'
      bat 'mvnw.cmd package -DskipTests'
      }
      }
   }

   post{
   success{
   echo 'Build Successful!'
   }
   failure{
   echo 'Build Failed'
   }
   }
}