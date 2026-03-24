   public class e28_vetor_indices_media_proximo_anterior
   {
      public static void main ( String args [] )
      {

         int a [] = {32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};

         int n = a.length;

         //vetor b
         int b [] = new int [n];   
         int m = a.length;

         int i=0;
         
         //código
         for (n=1; n<a.length-1; n++)
         {     
         
          if (((a[n-1] + a[n+1])/2) == a[n])
          {
           b[i]=n;
           i++;
          }
          
         }
         
         m=i;
         
         //resposta, * não modificar *
         String saida = "Resposta:\n";
         
         for (i = 0; i < m; i++)
            saida = saida + b[i] + " ";
         saida = saida + "\nFim.";
         System.out.println(saida);

      }
   }