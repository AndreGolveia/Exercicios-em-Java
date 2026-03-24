public class selecsort
{

   public static void selectsort(int vet[]){
   
      int menor;
   
      for(int i=0;i<vet.length-1;i++)
      {
         menor=i;
      
         for(int j=i+1;j<vet.length;j++)
         {
            if(vet[j]<vet[menor])
               menor=j;
         }
      
         int aux= vet[i];
         vet[i]=vet[menor];
         vet[menor]=aux;
      }
      
      for(int k=0;k<vet.length;k++)
         System.out.print(vet[k]+",");
   }

   public static void main (String args[]){
   
      int vet[] = {20,13,76,45,10,5,23};
      selectsort(vet);
   
   }


}