import java.util.Scanner;

public class testewhile{

   public static void main(String args []){
   
      Scanner e= new Scanner(System.in);
      int n1, n2;
   
      System.out.println("N1:");
      n1=e.nextInt();
   
      System.out.println("N2:");
      n2=e.nextInt();
      
   
      
      while(n1>=n2){
         
         n2++;
         System.out.println(n2);
         
      }
      
      
      
      System.out.println(n2+","+n1);
      
   }

}
