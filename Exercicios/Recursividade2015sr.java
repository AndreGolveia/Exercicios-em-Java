public class Recursividade2015sr {
	
   public static int aux,aux2,aux3,aux4,auxH=0,auxF=0;

	/* Esta classe se destina apenas a exercitar conceitos de recursividade.
	 * Cada método proposto tem um objetivo próprio. Todos eles devem ser 
	 * chamados pelo método main.
	 */
	
	/* Exercício A: teste o método a seguir, que resolve o problema da
	 * Torre de Hanói. Ele édifirente do implementado em classe pois 
	 * retorna a quantidade de movimentos realizados 
	 * Tente observar a operação dele, usando os recursos
	 * da plataforma que você estiver usando (execução passo-a-passo,
	 * verificação do "call stack", etc.
	 * 
	 */
	
   int Hanoi (char ini, char fim, char aux, int n) {
      if (n > 0) {
         int x=0;
         x += Hanoi (ini, aux, fim, n - 1);
         System.out.println ("Mova o disco " + n + 
            	" de " + ini + " para " + fim + ".");
         x += Hanoi (aux, fim, ini, n - 1);
         x++;
         return x;			
      }
      else
         return 0;		
   }
	
	/* Exercício B: seqüência de Fibonacci.
	 * A seqüência de Fibonacci já é conhecida de vocês. Vamos
	 * usar a seguinte definição para uma função que calcula o n-ésimo
	 * termo desta seqüência:
	 * 
	 * Fibo (0) = 0, Fibo (1) = 1, 
	 * Fibo (n) = Fibo (n - 1) + Fibo (n - 2) para todo n > 1
	 * 
	 * Vocês já devem ter visto uma implementação usando loops, é muito
	 * simples. A implementação recursiva é ainda mais simples, mas é
	 * ineficiente: faz muito mais somas!
	 * 
	 * O método a seguir calcula os termos da seqüência de Fibonacci. Faça
	 * alguns testes, aumentando cada vez mais o valor do argumento.
	 * Tente, por exemplo, para n = 45.
	 * 
	 * Faça uma modificação que permita que seja calculado o número total 
	 * de somas realizadas para calcular um termo da seqüência de Fibonacci.
	 * Você pode ter que criar uma nova variável, mas onde?
	 * 
	 */

   long Fibo (int n) {
      if (n <= 2)
      {
         return 1;
      }
      else {
         return Fibo (n - 1) + Fibo (n - 2);	
      }	
   
   }
	
	// Resposta:
   long Fibo2 (int n) 
   { 
      auxF++;
      if (n <= 2)
      {
         return 1;
      }
      else {
         return Fibo2 (n - 1) + Fibo2 (n - 2);	
      }	
   
   
   }


	/*
	 * Usando a mesma idéia, modifique o método Hanoi para que ele imprima o
	 * número do passo em que cada movimento é realizado. Por exemplo,
	 * 
	 * 1: Mova o disco 1 de A para B.
	 * 2: Mova o disco 2 de A para C.
	 * etc.
	 */
	
	// Resposta:
   int Hanoi2 (char ini, char fim, char aux, int n) {
      if (n > 0) {
         int x=0;
       
         x += Hanoi2 (ini, aux, fim, n - 1);
         
         auxH++;
         
         System.out.println (auxH+":Mova o disco " + n + 
            	" de " + ini + " para " + fim + ".");
         x += Hanoi2 (aux, fim, ini, n - 1);
         x++;
         return x;			
      }
      else
         return 0;		
   }

	

	/* Exercício C: Soma de quadrados.
	 * Alguns procedimentos com loops são muito fáceis de se adaptar
	 * para recursividade. Crie um método capaz de calcular a soma
	 * dos n primeiros quadrados perfeitos, usando recursividade.
	 * 
	 * Para facilitar, é dado um método que faz o mesmo, usando loop.
	 */
	
   int somaQ (int n) {
      int i, s = 0;
      for (i = 1; i <= n; i++)
         s += i * i;
      return s;
   }
	
	// Resposta:
   int somaQr (int n) {
      if(n==0)
         return 0;
      else 
         return n*n+somaQr(n-1);
   }

	
	/* Exercício D: Cálculo do MDC.
	 * Alguns procedimentos recursivos são muito fáceis de se adaptar
	 * para loops, como é o caso do cálculo do fatorial e da seqüência
	 * de Fibonacci. Outros são bem mais difíceis, como é o caso da
	 * solução da Torre de Hanói.
	 * 
	 * A seguir é dado o método de cálculo do MDC de dois números.
	 * Para simplificar, supõe-se que n >= m >= 0. O método é recursivo.
	 * Tente adaptá-lo para trabalhar com um loop, sem recursão.
	 */
	
   int mdc (int n, int m) {
      if (m == 0)
         return n;
      else
         return mdc (m, n % m);		
   }
	
	// resposta:
   int mdc2 (int n, int m) {
      int i, mdc = 0, aux=0;
      for (i = 1; i <= n; i++)
      {
         if(m==0)
         {
            return n;
         }
         
         mdc += n % m;
         aux=m;
         m= n%m;
         n=aux;
      }
      return mdc;		
   }

	

	/* Exercício E: Cálculo de potência.
	 * 
	 * Construa um método de cálculo de potência de um número.
	 * Assim temos um x elevado a y que o método calcula de maneira recursiva.
	 */

	// respostas:
   int pot (int x, int y) {
      if (y == 0)
         return 1;
      else
         return x*pot(x,y-1);
   } 


   public static void main(String[] args) {
   	
      Recursividade2015sr r = new Recursividade2015sr ();
   	
      System.out.println ("Testando Hanoi:");
      System.out.println (r.Hanoi('A', 'B', 'C',4));
      System.out.println ("Testando Fibonacci:");
      System.out.println (r.Fibo (10));
      System.out.println ("Testando Fibonacci2:");
      for(int i= 1; i<=10; i++){   
         System.out.println ("Fibonacci de "+i+": "+r.Fibo2(i));
         System.out.println ("Chamadas no Fibonacci de "+i+": "+auxF);
         auxF=0;
      }
      System.out.println ("Testando Hanoi modificada:");
      r.Hanoi2('A', 'B', 'C',4);
      System.out.println ("Testando mdc recursivo:");
      System.out.println (r.mdc (1210, 2585));
      System.out.println (r.mdc (12, 18));
      System.out.println ("Testando mdc iterativo:");
      System.out.println (r.mdc2 (1210, 2585));
      System.out.println (r.mdc2 (12, 18));
      System.out.println ("Testando soma de quadrados:");//Eu mudei essa resposta pois antes estava : (Testando Potenciação)
      System.out.println (r.somaQ  (3));
      System.out.println (r.somaQr (3));
      System.out.println (r.somaQ  (7));
      System.out.println (r.somaQr (7));
      System.out.println ("Testando Potenciação:");
      System.out.println (r.pot (3, 14));
   }

}
