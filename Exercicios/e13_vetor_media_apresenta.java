   import java.io.*;
   import java.util.Scanner;
   public class e13_vetor_media_apresenta
   {
      public static void main ( String args [] )
      {
         Scanner entrada = new Scanner(System.in);

         int vetor [] = new int [50];
			int i;
			float soma=0, media;

         try
			{
			 for (i=0; i<50; i++)
			 {
	        System.out.print("Entre com valor "+i+": ");
			  vetor[i] = entrada.nextInt();
			  soma=soma+vetor[i];
			 }
			 
			 media=soma/50;
			 System.out.print("Media = "+media+"\n");
			 
			 System.out.print("\nVetores com valor menor que a média: \n");
			 for (i=0; i<50; i++)
			 {
			  if (vetor[i] < media)
			  {
			   System.out.print("Vetor["+i+"] = "+vetor[i]+"\n");
			  }
			 } 
			 
			}	
				
            catch (Exception e) 
				{
               System.out.println("Ocorreu um erro durante a leitura!");
            }
      }
   }