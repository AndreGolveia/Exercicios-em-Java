import java.io.*;
import java.util.Scanner;
public class Ex02C
{      
 
   public static int buscaposicbin(int vet[],int x) 
   {
      final int n = vet.length;
      int inicio=0,fim=n-1,meio;
      while (inicio<=fim){
         meio=(inicio+fim)/2;
         if (x == vet[meio])
            return meio;
         else
            if (vet[meio] < x)
               inicio = meio+1;
            else
               fim = meio-1;
      }
      return -1; 
   }

   public static void main( String args [] )
   {
      int i, x=0;
      int vet [] ={9, 11, 16, 25, 28, 31, 35, 42, 47, 50, 66};         
      int n = vet.length;
                
      x=buscaposicbin(vet, 35);
      
      System.out.println(x);
   }
 
}