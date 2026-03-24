import java.io.*;
import java.util.Scanner;
public class Ex03
{
   public static void main ( String args [] )
   {
      Scanner entrada = new Scanner(System.in);
      float n1,n2;
      float i = 0;
   
      try{
         System.out.print("Entre dois valores:\n");
         n1 = entrada.nextFloat(); 
         n2 = entrada.nextFloat(); 
         if(n1>n2)
         {
            System.out.print("O primeiro valor é maior\n");
         
         }
         else{
            System.out.print("O segundo valor é maior\n");
         
         }
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   }
}