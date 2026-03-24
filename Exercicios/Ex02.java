import java.io.*;
import java.util.Scanner;
public class Ex02
{
   public static void main ( String args [] )
   {
      Scanner entrada = new Scanner(System.in);
      float n1,n2,tot;
      float i = 0;
      
      try{
         System.out.print("Entre com o valor do quilo:\n");
         n1 = entrada.nextFloat(); 
         System.out.print("Entre com a quantidade de quilos consumida:\n");
         n2 = entrada.nextFloat(); 
         tot = n1*n2;
         String saida = "Conta:\n";
         saida = saida + n1 + " X " + n2 + " = " + tot;
         saida = saida + "\nValor a ser pago:\n" + tot;
         saida = saida + "\nFim.";
         System.out.print(saida);
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   }
}