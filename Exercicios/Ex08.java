import java.io.*;
import java.util.Scanner;
public class Ex08
{
   public static void main ( String args [] )
   {
      Scanner entrada = new Scanner(System.in);
      int n1;
      int i = 0;
   
      try{
         System.out.print("Entre o código:\n");
         n1 = entrada.nextInt();
         
         System.out.print("Produto: ");
      	
         switch (n1)
         {
            case 1: System.out.print("Parafuso");
               break;
            case 2: System.out.print("Porca");
               break;
            case 3: System.out.print("Prego");
               break;
            default : System.out.print("Diversos");
         }         
      
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   }
}