   import java.io.*;
   import java.util.Scanner;
   public class e5_impar
   {
      public static void main ( String args [] )
      {
         Scanner entrada = new Scanner(System.in);

         float n1;

         int i = 0;

         try{
            System.out.print("Entre com valor:\n");
            n1 = entrada.nextInt();

            if (n1%2 == 0)
				{
				 System.out.print("Par");
				}
				else
				{
				 System.out.print("Impar");
				}

         } 
            catch (Exception e) {
               System.out.println("Ocorreu um erro durante a leitura!");
            }
      }
   }