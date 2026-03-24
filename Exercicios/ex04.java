public class ex04
{
   public static void main ( String args [])
   {
      float n1=0, n2=0, n3=0, n4=0, men=0;
   try{
   System.out.print("Entre com quatro valores:\n");
   n1 = entrada.nextFloat();
   n2 = entrada.nextFloat();
   n3 = entrada.nextFloat();
   n4 = entrada.nextFloat();
   
   if(n1<n2&&n1<n3&&n1<n4)
   System.out.println("O primero é o menor.");
   if(n2<n1&&n2<n3&&n2<n4)
   System.out.println("o segundo é o menor");
   if(n3<n1&&n3<n2&&n3<n4)
   System.out.println("O terceiro é o menor.");
   if(n4<n1&&n4<n2&&n4<n3)
   System.out.println("o quarto é o menor");

   }
   catch (Exception e) {
   System.out.println("Ocorreu um erro durante a leitura!");
   }
   
   }

}