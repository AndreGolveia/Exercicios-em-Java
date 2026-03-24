   import java.io.*;
   import java.util.Scanner;
   public class e2_kilo
   {
      public static void main ( String args [] )
      {
         Scanner entrada = new Scanner(System.in);

         float n1,n2,total;

         int i = 0;

         try{
            System.out.print("Kilos do produto?\n");
            n1 = entrada.nextFloat();
				System.out.printf("Preço por kilo?\n");
            n2 = entrada.nextFloat();

            total = n1*n2;

            System.out.print("Valor a ser pago = "+total);
         } 
            catch (Exception e) {
               System.out.println("Ocorreu um erro durante a leitura!");
            }
      }
   }