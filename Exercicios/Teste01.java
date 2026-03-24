import java.io.*;
import java.util.Scanner;
public class Teste01
{      
 public static int cont=0;
 
   public static int contabinrec(int vet[],int inicio,int fim,int x) {
      if (inicio > fim)
         return cont;
      else {
         int meio=(inicio+fim)/2;
         if (x == vet[meio])
            return contabinrec(vet, inicio, fim, x);
         else
            if (vet[meio] < x)
               return contabinrec(vet, meio+1, fim, x);
            else
               return contabinrec(vet, inicio, meio-1, x);
      }
   }   
   
   
   public static void main( String args [] )
   {
      int i, x=0;
      int vet [] ={9, 11, 16, 25, 28, 28, 31, 35, 42, 47, 47, 50, 66};         
      int n = vet.length;
                
      x=contabinrec(vet, vet[0], vet[n-1], 35);
      
      System.out.println(x);
   }
 
}