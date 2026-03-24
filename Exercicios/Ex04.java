import java.io.*;
import java.util.Scanner;
public class Ex04
{
   public static void main ( String args [] )
   {
      Scanner entrada = new Scanner(System.in);
      float n1,n2,n3,n4;
      float i = 0;
   
      try{
         System.out.print("Entre quatro valores:\n");
         n1 = entrada.nextFloat(); 
         n2 = entrada.nextFloat(); 
         n3 = entrada.nextFloat(); 
         n4 = entrada.nextFloat(); 
      	
         if(n1<n2&&n1<n3&&n1<n4)
         {
            System.out.print("O primeiro valor é menor\n");
         }
      	
         if(n2<n1&&n2<n3&&n2<n4)
         {
            System.out.print("O segundo valor é menor\n");
         }
      	
         if(n3<n1&&n3<n2&&n3<n4)
         {
            System.out.print("O terceiro valor é menor\n");
         }
      	
         if(n4<n1&&n4<n2&&n4<n3)
         {
            System.out.print("O quarto valor é menor\n");
         }
      	
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   }
}