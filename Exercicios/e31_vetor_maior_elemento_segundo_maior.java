   public class e31_vetor_maior_elemento_segundo_maior
   {
      public static void main ( String args [] )
      {

         int a [] = {32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};

         int n = a.length;

         //vetor b
         int b [] = new int [n];   
         int m = 2;

         int i=0;
         
         //código
         for (n=0; n<a.length; n++)
         {     
         
          if (n == 0)
          {
            b[i]=a[n];
            b[i+1]=a[n];
          }
          
          if (a[n] > b[i])
          {
           b[i+1]=b[i];
           b[i]=a[n];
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