import java.io.*;
import java.util.Scanner;
public class Ex13
{
   public static void main ( String args [] )
   {
   
      BufferedReader entrada;
      entrada = new BufferedReader( new InputStreamReader (System.in) );
      
      try{
      
         float [] vetor = new float [50];
         float soma=0, media;
         int i=0, j=0;
      
         for(i=0;i<50;i++)
         {
            j++;
            System.out.println("Qual é o " + j + "º valor?" );
            vetor [i] = Float.parseFloat( entrada.readLine() );
            soma = soma + vetor[i];
         
         } 
         
         media = soma/i;
         System.out.println("Média:" + media+"\nValores menores:");
      
         for(i=0;i<50;i++)
         {
         
            if(vetor[i]<media)
            {
               System.out.println("Vetor[" + i + "]: " + vetor[i]);
            }
           
         }
                 
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   }
}