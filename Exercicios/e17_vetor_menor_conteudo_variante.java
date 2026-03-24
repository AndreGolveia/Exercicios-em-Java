   public class e17_vetor_menor_conteudo_variante
   {
      public static void main ( String args [] )
      {

         int a [] = {32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};

         int n = a.length;

         //vetor b
         int b [] = new int [n];
         int m = 1;

         int i=0, menor=0;

         //código
         for (n=0; n<a.length; n++)
         {
          if (n == 0)
          {
           b[i]=a[n];
           menor=n;
          }
          
         //subst. < por <=
         //assim quando for igual o maior vai ser gravado
          if (a[n] <= b[i])
          {
           b[i]=a[n];
           menor=n;
          }
          
         }
         
         b[i]=menor;
         
         //resposta, * não modificar *
         String saida = "Resposta:\n";
         
         for (i = 0; i < m; i++)
            saida = saida + b[i] + " ";
         saida = saida + "\nFim.";
         System.out.println(saida);

      }
   }