   import java.io.*;
   import java.util.Scanner;
   public class e3_maior
   {
      public static void main ( String args [] )
      {
         Scanner entrada = new Scanner(System.in);

         float n1,n2,maior;

         int i = 0;

         try
			{
            System.out.print("Entre com valor 1:");
            n1 = entrada.nextFloat();
            System.out.print("Entre com valor 2:");
            n2 = entrada.nextFloat();
            
            if (n1 > n2)
            {
             maior=n1;
            }
            else
            {
             maior=n2;
            }
				
				System.out.print("O maior valor é: "+maior);
         } 
            catch (Exception e) {
               System.out.println("Ocorreu um erro durante a leitura!");
            }
      }
   }