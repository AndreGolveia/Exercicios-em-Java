public class e33_vetor_crescente
{
   public static void main ( String args [] )
   {
   
      int a [] = {32,45,89,66,12,35,10,96,38,15,13,11,65,81,35,64,16,89,54,19};
   
      int n = a.length;
   
      //vetor b
      int b [] = new int [n];   
      int m = a.length;
   
      int i=0, x=0, p=0, flag=0, pmaior=0;
         
      //código
      for (x=0; x<a.length; x++)
      {
         for (n=0; n<a.length; n++)
         {            
            if (flag == 0)
            {
               //se n=-1, sobe uma pos.
               while (flag == 0)
               {
                //trata o primeiro como menor, != -1
                if (a[n] != -1)
                {
                 b[i]=a[n];
                 flag=1;
                 pmaior=n;
                }
                n++;
               }
            }
          
            //confere se o num < menor, guarda pos. do menor
            if (a[n] < b[i] && a[n] != -1)
            {
               b[i]=a[n];
               pmaior=n;
            }
          
            //anula o valor, sobe uma posição e libera o if
            if (n == (a.length-1))
            {
               a[pmaior]=-1;
               i++;
               flag=0;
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