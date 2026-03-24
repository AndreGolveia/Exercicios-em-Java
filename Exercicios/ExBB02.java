public class ExBB02{

   public static int buscabinaria(int vet[],int x) {
      
      int r1=0;
      
      final int n=vet.length;
      int inicio=0, fim=n-1, meio;
      while(inicio<=fim){
         meio=(inicio+fim)/2;
         r1++;
         if(x==vet[meio])
            return r1;
         else
            if(vet[meio]<x){
               r1++;
               inicio=meio+1;
            }
            else{
               r1++; 
               fim=meio-1;
            }
      }
            
      return r1*-1;
   }

   public static int buscabinariar(int vet[], int inicio, int fim, int x){
   
      int r2=0;
      
      r2++;
   
      if(inicio>fim)
         return r2*-1;
      else{
         int meio=(inicio+fim)/2;
         if(x == vet[meio]){
            r2++;
            return r2;
         }
         else{
            r2=r2+2;
            if(vet[meio]<x)
               return buscabinariar(vet,meio+1,fim,x);
            else
               return buscabinariar(vet, inicio, meio-1, x);
         }
      
      }
   }

   public static void main (String args[]){
   
      int vet[]= {4,7,13,18,22,29,40};
      
      int x,y;
   
      x=buscabinaria(vet,6);
      
      System.out.println("Busca binaria iterativa:");
      System.out.println(x);
      
      y=buscabinariar(vet,0,vet.length,22);
      
      System.out.println("Busca binaria recursiva");
      System.out.println(y);
      
   }

}