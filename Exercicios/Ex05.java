import java.io.*;
import java.util.Scanner;
public class Ex05
{
   public static void main ( String args [] )
   {
      Scanner entrada = new Scanner(System.in);
      float n1,n2;
      float i = 0;
   
      try{
         System.out.print("Entre o número:\n");
         n1 = entrada.nextFloat();
         n2 = n1%2;
      
         if(n2==0)
         {
            System.out.print("O número é par\n");
         }
         else{
            System.out.print("O número é impar\n");
         }
      	
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   }
}