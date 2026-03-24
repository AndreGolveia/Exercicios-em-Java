public class bubblesort{

   public static void bubble(int vet[]){
      int aux;
      for(int i=0;i<vet.length-1;i++){
         for(int j=0;j<vet.length-1-i;j++){
            if(vet[j]>vet[j+1]){
               aux=vet[j];
               vet[j]=vet[j+1];
               vet[j+1]=aux;
            
            }
         }
      }
      
      for(int k=0;k<vet.length;k++)
         System.out.print(vet[k]+",");

   }


   public static void main (String args[]){
   
      int vet[] = {20,13,76,45,10,5,23};
      bubble(vet);
   
   }


}