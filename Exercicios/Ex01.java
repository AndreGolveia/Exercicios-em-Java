import java.io.*;
import java.util.Scanner;
public class Ex01
{
   public static void main ( String args [] )
   {
      Scanner entrada = new Scanner(System.in);
      int n1,n2,tot,t=0;
      int i = 0;
   
      try{
         System.out.print("Entre com o valor pago:\n");
         n1 = entrada.nextInt(); 
         System.out.print("Entre com o valor do produto:\n");
         n2 = entrada.nextInt(); 
         tot = n1-n2;
         
         String saida = "Conta:\n";
         saida = saida + n1 + " - " + n2 + " = " + tot + "\n";
         saida = saida + "Troco:\n" + tot;
         saida = saida + "\nFim.";
         System.out.print(saida);
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   }
}