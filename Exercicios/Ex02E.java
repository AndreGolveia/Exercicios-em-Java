import java.io.*;
import java.util.Scanner;
public class Ex02E
{      
 
   public static int conta(int vet[],int x) 
   {
      final int n = vet.length;
      int cont=0;
      
      for (int i=0;i<n;i++)
         if (x == vet[i])
            cont++;
      return cont;  
   }

   public static void main( String args [] )
   {
      int i, x=0;
      int vet [] ={32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};         
      int n = vet.length;
                
      x=conta(vet, 89);
      
      System.out.println(x);
   }
 
}