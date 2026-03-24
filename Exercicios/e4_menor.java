   import java.io.*;
   import java.util.Scanner;
   public class e4_menor
   {
      public static void main ( String args [] )
      {
         Scanner entrada = new Scanner(System.in);

         int n1, n2, n3, n4, menor;
			
         try
			{
             System.out.print("Entre com valor 1: \n");
				 n1 = entrada.nextInt();
				 menor=n1;
				 
				 System.out.print("Entre com valor 2: \n");
				 n2 = entrada.nextInt();
				 
				 if (n2 < menor)
				 {
				  menor = n2;
				 }
				 
				 System.out.print("Entre com valor 3: \n");
				 n3 = entrada.nextInt();
				 
				 if (n3 < menor)
				 {
				  menor = n3;
				 }
				 
				 System.out.print("Entre com valor 4: \n");
				 n4 = entrada.nextInt();
				 
				 if (n4 < menor)
				 {
				  menor = n4;
				 }
             
				System.out.print("O menor valor é: "+menor);
         } 
            catch (Exception e) 
				{
               System.out.println("Ocorreu um erro durante a leitura!");
            }
      }
   }