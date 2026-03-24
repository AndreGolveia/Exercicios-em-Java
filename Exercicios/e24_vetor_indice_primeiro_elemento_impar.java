   public class e24_vetor_indice_primeiro_elemento_impar
   {
      public static void main ( String args [] )
      {

         int a [] = {32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};

         int n = a.length;

         //vetor b
         int b [] = new int [n];
         int m = 1;

         int i=0;
         
         //caso nenhum
         b[i]=n;
  
         
         //código
         for (n=0; n<a.length; n++)
         {     
         
          if (a[n]%2 != 0)
          {
           b[i]=n;
           break;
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