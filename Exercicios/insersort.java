public class insersort
{
   public static void inser(int vet[]){
      
      int insert;
      
      for(int i=1; i<vet.length ; i++)
      {
         insert=vet[i];
         int moveitem=i;
      
         while(moveitem>0&&vet[moveitem-1]>insert)
         {
            vet[moveitem]=vet[moveitem-1];
            moveitem--;
         
         }
         vet[moveitem]=insert;
      }
               
      for(int k=0;k<vet.length;k++)
         System.out.print(vet[k]+",");
   
   }


   public static void main (String args[]){
   
      int vet[] = {20,13,76,45,10,5,23};
      inser(vet);
   
   }

}