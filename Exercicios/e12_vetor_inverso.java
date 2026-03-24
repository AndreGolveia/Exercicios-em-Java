   import java.io.*;
   import java.util.Scanner;
   public class e12_vetor_inverso
   {
      public static void main ( String args [] )
      {
         Scanner entrada = new Scanner(System.in);

         int vetor [] = new int [10];
			int i;

         try
			{
			 for (i=0; i<10; i++)
			 {
	        System.out.print("Entre com valor "+i+": ");
			  vetor[i] = entrada.nextInt();
			 }
			 
			 System.out.print("\n");
			 
			 for (i=9; i>=0; i--)
			 {
			  System.out.print("Vetor["+i+"] = "+vetor[i]+"\n");
			 }
			}	
				
            catch (Exception e) 
				{
               System.out.println("Ocorreu um erro durante a leitura!");
            }
      }
   }