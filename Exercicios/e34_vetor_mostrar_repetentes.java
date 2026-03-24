   public class e34_vetor_mostrar_repetentes
   {
      public static void main ( String args [] )
      {

         int a [] = {32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};

         int n = a.length;

         //vetor b
         int b [] = new int [n];   
         int m = a.length;

         int i=0, x=0, p=0;
         
         //código
         for (n=0; n<a.length; n++)
         {     
          for (x=0; x<a.length; x++)
          {
           //verifica se sao iguais e nao estao na mesma posicao
           //se sim grava em b, e sobe um
           if (a[n] == a[x] && n != x)
           {
            b[i]=a[n];
            i++;
           }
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