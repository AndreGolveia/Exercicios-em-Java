   public class e26_vetor_indice_descrecente_menor_cinquenta
   {
      public static void main ( String args [] )
      {

         int a [] = {32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};

         int n = a.length;

         //vetor b
         int b [] = new int [n];   
         int m = 12;

         int i=m, cont=0;
         
         //código
         for (n=0; n<a.length; n++)
         {     
         
          if (a[n] < 50)
          {
           b[i-1]=n;
           i--;
           cont=cont+1;
          }
          
         }
         
         //resposta, * não modificar *
         String saida = "Resposta:\n";
         
         for (i = 0; i < m; i++)
            saida = saida + b[i] + " ";
         saida = saida + "\nFim.";
         System.out.println(saida);

      }
   }