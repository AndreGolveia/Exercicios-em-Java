public class Ex29
{
   public static void main ( String args [] )
   {
   
      int a [] = {32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};
      int n = a.length;
      int b [] = new int [n];
      int m = 0;
      int i;
      int  t= a.length-1;
   
      try{
              
         for (i = 1; i < t/2; i++)
         {
          
            if(a[i] == a[t-i])
            {
               b[m]=i;
               m++;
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