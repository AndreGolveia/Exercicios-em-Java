   import java.io.*;
   import java.util.Scanner;
   public class e9_media_while
   {
      public static void main ( String args [] )
      {
         Scanner entrada = new Scanner(System.in);

         float n1, soma=0, media;
			int i=0;

         try
			{
			 while (i<50)
			 {
			  System.out.print("Valor ["+i+"]:");
			  n1 = entrada.nextInt();
			  soma=soma+n1;
			  i=i+1;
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