   import java.io.*;
   import java.util.Scanner;
   public class e7_produto_if
   {
      public static void main ( String args [] )
      {
         Scanner entrada = new Scanner(System.in);

         float n1;

         int i = 0;

         try{
            System.out.print("Entre com valor:\n");
            n1 = entrada.nextInt();

            if (n1 == 1)
				{
				 System.out.print("Parafuso");
				}
				if (n1 == 2)
				{
				 System.out.print("Porca");
				}
				if (n1 == 3)
				{
				 System.out.print("Prego");
				}
				if (n1 != 1 && n1 != 2 && n1 != 3)
				{
				 System.out.print("Diversos");
				}

         } 
            catch (Exception e) {
               System.out.println("Ocorreu um erro durante a leitura!");
            }
      }
   }