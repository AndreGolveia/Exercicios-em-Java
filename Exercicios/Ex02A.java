import java.io.*;
import java.util.Scanner;
public class Ex02A
{      
   public static int buscaposicao(int vet[],int x) 
   {
      final int n = vet.length;
      for (int i=0;i<n;i++)
         if (x == vet[i])
            return i;
      return -1;
   }

   public static void main( String args [] )
   {
      int i, x=0;
      int vet [] ={32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};         
      int n = vet.length;
                
      x=buscaposicao(vet, 89);
      
      System.out.println(x);
   }

}