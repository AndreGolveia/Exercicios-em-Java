import java.io.*;
import java.util.Scanner;
public class Ex12
{
   public static void main ( String args [] )
   {
   
      BufferedReader entrada;
      entrada = new BufferedReader( new InputStreamReader (System.in) );
      
      try{
      
         float [] vetor = new float [10];
         int i=0, j=11;
         
         System.out.println("Insira dez valores:" );
      
         for(i=0;i<10;i++)
         {
            vetor [i] = Float.parseFloat( entrada.readLine() );
         
         }   
         
         for(i=9;i>=0;i--)
         {
            j--;
            System.out.println("O valor da " + j + "ª posição é: " + vetor[i] );
         
         }   
      
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   }
}