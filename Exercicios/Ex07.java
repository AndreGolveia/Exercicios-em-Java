import java.io.*;
import java.util.Scanner;
public class Ex07
{
   public static void main ( String args [] )
   {
      Scanner entrada = new Scanner(System.in);
      float n1;
      float i = 0;
   
      try{
         System.out.print("Entre o código:\n");
         n1 = entrada.nextFloat();
         
         System.out.print("Produto:");
         
         if(n1==1)
         {
            System.out.print("Parafuso");
         }
         
         if(n1==2)
         {
            System.out.print("Porca");
         }
         
         if(n1==3)
         {
            System.out.print("Prego");
         }
      
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   }
}