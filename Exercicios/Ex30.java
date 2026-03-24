public class Ex30
{
   public static void main ( String args [] )
   {
   
      int a [] = {32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};
      int n = a.length;
      int b [] = new int [n];
      int i;
      int m=n , t=a.length-1;
   
      try{
      
         b[0]=a[0];
         b[t]=a[t];
         
         for (i = 1; i < n-1; i++)
         {
          
            b[i]=(a[i-1] + a[i] + a[i+1])/3;
             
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