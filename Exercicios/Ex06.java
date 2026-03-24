import java.io.*;
import java.util.Scanner;
public class Ex06
{
   public static void main ( String args [] )
   {
      Scanner entrada = new Scanner(System.in);
      float n1,n2,n3,s1,s2,s3;
      float i = 0;
   
      try{
         System.out.print("Entre três valores:\n");
         
         n1 = entrada.nextFloat();
         while(n1==0)
         {
            System.out.print("O valor não pode ser igual a zero:\n");
            n1 = entrada.nextFloat();
         }
      	
         n2 = entrada.nextFloat();
         while(n2==0)
         {
            System.out.print("O valor não pode ser igual a zero:\n");
            n2 = entrada.nextFloat();
         }
      	
         n3 = entrada.nextFloat();
         while(n3==0)
         {
            System.out.print("O valor não pode ser igual a zero\n");
            n3 = entrada.nextFloat();
         }
      	
         s1=n1+n2;
         s2=n2+n3;
         s3=n1+n3;
      	
         while(n1>s2||n2>s3||n3>s1)
         {
            System.out.print("Um lado não pode ser maior do que a soma dos outros dois\n");
         
            n1 = entrada.nextFloat();
            while(n1==0)
            {
               System.out.print("O valor não pode ser igual a zero:\n");
               n1 = entrada.nextFloat();
            }
         
            n2 = entrada.nextFloat();
            while(n2==0)
            {
               System.out.print("O valor não pode ser igual a zero:\n");
               n2 = entrada.nextFloat();
            }
         
            n3 = entrada.nextFloat();
            while(n3==0)
            {
               System.out.print("O valor não pode ser igual a zero\n");
               n3 = entrada.nextFloat();
            }
         
            s1=n1+n2;
            s2=n2+n3;
            s3=n1+n3;
         }
      	
         if(n1==n2&&n2==n3&&n1==n3)
         {
            System.out.print("O triangulo é eqüilátero\n");
         }
      	
         if(n1==n2&&n1!=n3||n2==n3&&n2!=n1||n1==n3&&n1!=n2)
         {
            System.out.print("O triangulo é isósceles\n");
         }
      	
         if(n1!=n2&&n2!=n3&&n1!=n3)
         {
            System.out.print("O triangulo é escaleno\n");
         }
      	
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   }
}