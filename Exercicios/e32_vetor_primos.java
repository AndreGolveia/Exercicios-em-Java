         public class e32_vetor_primos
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
         
          for (x=1; x<a[n]+1; x++)
          {
           if (a[n]%x == 0)
           {
            p++;
           }
           
           //verifica se tentou dividir por todos
           if (x == a[n])
           {
            //se há somente 2 divisores então é primo
            if (p == 2)
            {
             b[i]=a[n];
             i++;
            }
            
            //zera denovo
            p=0;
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