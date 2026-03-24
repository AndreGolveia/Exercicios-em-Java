public class Ex33
{
   public static void main ( String args [] )
   {
      int a [] =
         {32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};
      int n = a.length;
      int b [] = new int [n];
      int m = a.length;
      int i, j, menor, aux;
   
      try{
      
         for ( i = 0; i < a.length - 1; i++ )
         {
            menor = i; 
            for (  j = i + 1; j < a.length; j++ )
               if ( a [ j ] < a [ menor ] )
                  menor = j;
         
            aux = a [ i ];
            a [ i ] = a [ menor ];
            a [ menor ] = aux;
            
            b[i] = a[i];
            
         }
         
         b[m-1] = a[m-1];
      
                  
         String saida = "Resposta:\n";
         for (i = 0; i <m ; i++)
            saida = saida + b[i] + " ";
         saida = saida + "\nFim.";
         System.out.println(saida);
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   
   }
}