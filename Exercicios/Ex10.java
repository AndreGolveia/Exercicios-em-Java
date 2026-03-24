import java.io.*;
import java.util.Scanner;
public class Ex10
{
   public static void main ( String args [] )
   {
      Scanner entrada = new Scanner(System.in);
      float n1, soma=0, media;
      int i = 0;
   
      try{
      
         do{
         
            i++;
            System.out.println("Entre o valor: " + i);
            n1 = entrada.nextFloat();
            soma = soma + n1;
            
         }while(i<50);
      
         media = soma/50;
         System.out.println("Media=" + media);
      
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   }
}