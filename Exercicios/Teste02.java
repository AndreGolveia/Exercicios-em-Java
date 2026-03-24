import java.io.*;
import java.util.Scanner;
public class Teste02
{
   
   public static void selectSort (int vet [ ])
   {
      int menor; 
         
      for ( int i = 0; i < vet.length - 1; i++ )
      {
         menor = i; 
         for ( int j = i + 1; j < vet.length; j++ )
         {
            if ( vet [ j ] < vet [ menor ] )
            {
               menor = j;
            }
         }
         int aux = vet [ i ];
         vet [ i ] = vet [menor];
         vet [ menor ] = aux;
      }
   }
      
   public static int buscaposicao(int vet[],int x) 
   {
      final int n = vet.length;
      for (int i=0;i<n;i++)
         if (x == vet[i])
            return 1;
      return 0;
   }
   
   public static void main( String args [] )
   {
      int i, x=0;
      int vet [] = {13, 23, 3, 2, 10, 9, 15, 18, 20};
      int n = vet.length;
      	
      for(i=0; i<vet.length; i++)
      {
         System.out.println(vet[i]);
      }
         
      System.out.println(" ");
      	
      selectSort(vet);
      	
      for(i=0; i<vet.length; i++)
      {
         System.out.println(vet[i]);
      }
         
      System.out.println(" ");
         
      x=buscaposicao(vet, 20);
         
      System.out.println(x);
      
      
      
   }
   
}