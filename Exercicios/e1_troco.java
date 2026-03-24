   import java.io.*;
   import java.util.Scanner;
   public class e1_troco
   {
      public static void main ( String args [] )
      {
      /* cria mecanismo para fazer a leitura dos dados pelo console*/
         Scanner entrada = new Scanner(System.in);
      /* Declare aqui as variáveis necessárias */
         int n1,n2,troco;
      /* Inclua aqui as variáveis de controle de laços se necessárias. */
         int i = 0;
      /* Coloque aqui as instruções para leitura dos dados */
         try{
            System.out.print("Valor pago?:\n");
            n1 = entrada.nextInt();
				System.out.printf("Valor do produto?\n");
            n2 = entrada.nextInt();

            troco = n1-n2;
         /* Coloque aqui o código para mostrar os resultados */
         /*   String saida = "Resposta:\n";
            saida = saida + n1 + " + " + n2 + " = " + tot;
            saida = saida + "\nFim."; */
            System.out.print("Troco = "+troco);
         } 
            catch (Exception e) {
               System.out.println("Ocorreu um erro durante a leitura!");
            }
      }
   }