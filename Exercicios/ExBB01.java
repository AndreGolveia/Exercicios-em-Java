public class ExBB01{

   public static boolean buscabinaria(int vet[],int x) {
      
      final int n=vet.length;
      int inicio=0, fim=n-1, meio;
      while(inicio<=fim){
         meio=(inicio+fim)/2;
         if(x==vet[meio])
            return true;
         else
            if(vet[meio]<x)
               inicio=meio+1;
            else 
               fim=meio-1;
      }
            
      return false;
   }

   public static boolean buscabinariar(int vet[], int inicio, int fim, int x){
   
      if(inicio>fim)
         return false;
      else{
         int meio=(inicio+fim)/2;
         if(x == vet[meio])
            return true;
         else
            if(vet[meio]<x)
               return buscabinariar(vet,meio+1,fim,x);
            else
               return buscabinariar(vet, inicio, meio-1,x);
      
      }
   }

   public static void main (String args[]){
   
      int vet[]= {4,7,13,18,22,29,40};
      
      boolean x,y;
   
      x=buscabinaria(vet,4);
      
      System.out.println("Busca binaria iterativa:");
      System.out.println(x);
      
      y=buscabinariar(vet,0,vet.length,22);
      
      System.out.println("Busca binaria recursiva");
      System.out.println(y);
      
   }

}