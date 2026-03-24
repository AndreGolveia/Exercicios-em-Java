   import java.io.*;
   import java.util.Scanner;
   public class e6_triangulo
   {
      public static void main ( String args [] )
      {
         Scanner entrada = new Scanner(System.in);

         int n1,n2,n3;
			int flag=0, flag2=0;

         try{
            System.out.print("Lado 1?\n");
            n1 = entrada.nextInt();
				System.out.print("Lado 2?\n");
            n2 = entrada.nextInt();
				System.out.print("Lado 3?\n");
				n3 = entrada.nextInt();
				
				if (n1 == 0 || n2 == 0 || n3 == 0)
				{
				 System.out.print("Não forma um triangulo");
				 flag2=1;
				}
				
				if (n1 > n2+n3 || n2 > n1+n3 || n3 > n2+n1)
				{
				 System.out.print("Não forma triangulo");
				 flag2=1;
				} 
				
				if (n1 == n2 && n1 == n3)
				{
				 System.out.print("Equilatero");
				 flag=1;
				}
				
				if (n1 == n2 || n1 == n3 || n2 == n3)
				{
				 if (flag == 0 && flag2 == 0)
				 {
				  System.out.print("Isósceles");
				 }
				}
				
				if (n1 != n2 && n1 != n3 && n2 != n3)
				{
				 if (flag == 0 && flag2 == 0)
				 {
				  System.out.print("Escaleno");
				 }
				}

         } 
            catch (Exception e) {
               System.out.println("Ocorreu um erro durante a leitura!");
            }
      }
   }