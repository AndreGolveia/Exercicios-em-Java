   import java.io.*;
   import java.util.Scanner;
   public class e11_media_for
   {
      public static void main ( String args [] )
      {
         Scanner entrada = new Scanner(System.in);

         float n1, soma=0, media;
			int i=0;

         try
			{
			 for (i=0; i<50; i++)
			 {
	        System.out.print("Entre com valor "+i+":");
			  n1 = entrada.nextInt();
			  soma=soma+n1;
			 }
			 		 
			 media=soma/i;      
			
			System.out.print("Media = "+media);
			}	
				
            catch (Exception e) 
				{
               System.out.println("Ocorreu um erro durante a leitura!");
            }
      }
   }