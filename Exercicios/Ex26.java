public class Ex26
{
   public static void main ( String args [] )
   {
   
      int a [] = {32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};
      int n = a.length;
      int b [] = new int [n];
      int m = 0;
      int i;
   
      try{
      
         for (i = 0; i < a.length; i++)
         {
         
            if(a[i]<50)
            {
               m++;
            }
         }
      
         n=m;
         
         for (i = 0; i < a.length; i++)
         {
         
            if(a[i]<50)
            {
               b[n-1]=i;
               n--;
            }
         }
      
         
         String saida = "Resposta:\n";
         for (i = 0; i < m; i++)
            saida = saida + b[i] + " ";
         saida = saida + "\nFim.";
         System.out.println(saida);
         
      } 
      catch (Exception e) {
         System.out.println("Ocorreu um erro durante a leitura!");
      }
   
   }
}