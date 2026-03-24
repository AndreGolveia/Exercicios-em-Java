import java.io.*;
import java.util.Scanner;
public class Ex02D
{      
   public static int cont=0;
 
   public static int contabinrec(int vet[],int inicio,int fim,int x) {
      if (inicio > fim)
         return cont;
      else {
         int meio=(inicio+fim)/2;
         if (x == vet[meio]){
            cont++;
            return contabinrec(vet, meio+1, fim, x);
         }
         else{
            if (vet[meio] < x)
               return contabinrec(vet, meio+1, fim, x);
            else
               return contabinrec(vet, inicio, meio-1, x);
         }
      }
   }   
   
   
   public static void main( String args [] )
   {
      int i, x=0;
      int vet [] ={9, 11, 16, 25, 28, 28, 31, 35, 42, 47, 47, 50, 66};         
      int n = vet.length;
      int inicio=0,fim=n-1;
                
      x=contabinrec(vet, inicio, fim, 28);
      
      System.out.println(x);
   }
 
}