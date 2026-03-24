import java.util.*;
public class ComparaSorts2015 {

   /*
    * A seguir é dado um método que preenche o início de um vetor (da 
    * posição 0 até a posição n - 1) com números aleatórios entre 0 e max.
    */
	
   public static void preencheAleatorio (int [] v, int max)
   {
      Random r = new Random ();
      for (int i = 0; i < v.length; i++)
         v [i] = r.nextInt (max + 1);
   }
	
   /* Exercicio A 
	 * 
	 * Faça testes com todos os três métodos de ordenação estudados com os vetores preenchidos 
    * com os métodos desenvolvidos logo acima. Verifique o que acontece em cada um dos 
    * casos, aumentando o número de elementos e verificando o tempo de execução.
	 *	
	 *	Use System.currentTimeMillis() para extrair tempo em Milisegundos
	 * Use System.nanoSeconds() para extrair o tempo em Nanosegundos 
	 * Subtraia o tempo inicial do final para saber o tempo de execução da rotina
    *
    *	Exemplo:
	 *	
	 *	long inicio = System.nanoTime();
	 *	// processamento...
	 *	long fim = System.nanoTime() - inicio;
    *
    * Com centenas de testes para cada método é possível tirar uma média de tempo interessante...
    *
    * Se quisesse poderia também comparar a quantidade de atribuições e a quantidade de comparações contando-as... 
    *
    */
	
   // Segue o exemplo com o Selection Sort Convencional

   public static void selectionSort(int v[]) {
   			
      for(int i=0;i<v.length-1;i++){
         int menor=i;
         for(int j=i+1;j<v.length;j++){
            if(v[menor] > v[j])
               menor = j;
         }
         int aux=v[i];
         v[i]=v[menor];
         v[menor]=aux;		
      }
   }

   public static void insertSort(int vet [ ] )
   {
      int insert; // variável temporária para o elemento a inserir
   
      // loop até o último elemento
      for ( int i = 1; i < vet.length; i++ )
      {
         // guarda o valor do elemento corrente
         insert = vet [ i ]; 
      
         // inicializa a variável de localização
         int moveItem = i; 
      
         // procura lugar para colocar o elemento
         while ( moveItem > 0 && vet [ moveItem - 1 ] > insert )
         {
            // muda uma posição a direita
            vet [ moveItem ] = vet [ moveItem - 1 ];
            moveItem--;
         }
      
         vet [ moveItem ] = insert;  // coloca o elemento no lugar
      } 	
   }  
   
   public static void bubbleSort( int vet [ ] )
   
   {
      int aux; // variável auxiliar para trocas
      
      // loop até o último elemento
      for ( int i = 0; i < vet.length - 1; i++ ){
         for ( int j = 0; j < vet.length-1 - i; j++ ){
         // troca j com j+1
            if (vet[ j ] > vet[ j+1]) {
               aux = vet [ j ]; 
               vet [ j ] = vet [ j+1]; 
               vet [ j+1] = aux; 
            }
         }
      }
   }
         
   /* Exercicio B 
	 * 
	 * Altere os três métodos de ordenação estudados para que eles RETORNEM a quantidade de 
    * ATRIBUIÇÕES realizadas com elementos do vetor. Verifique o que acontece em cada um dos 
    * casos, aumentando o número de elementos e verificando o tempo de execução.
	 */	

   // Resposta:
   
   public static void selectionSort2(int v[]) {
   
      int contselec=0;
      for(int i=0;i<v.length-1;i++){
      
         int menor=i;
         for(int j=i+1;j<v.length;j++){
            if(v[menor] > v[j]){
               menor = j;
            }
         }
         int aux=v[i];
         v[i]=v[menor];
         v[menor]=aux;	
         contselec += 3;		
      }
      System.out.println ("\nAtribuições em selection sort2 = " + contselec + "\n");
   }

   public static void insertSort2(int vet [ ] )
   {
      int insert, continsert=0;       
      
      for ( int i = 1; i < vet.length; i++ )
      {
         insert = vet [ i ]; 
         int moveItem = i; 
         
         while ( moveItem > 0 && vet [ moveItem - 1 ] > insert )
         {
            vet [ moveItem ] = vet [ moveItem - 1 ];
            moveItem--;
            continsert++;
         }
      
         vet [ moveItem ] = insert;  
         
         continsert += 2;// 2 = (insert = vet [ i ])+(vet [ moveItem ] = insert)
      } 	
      System.out.println ("\nAtribuições em insertion sort2 = " + continsert + "\n");
   }  
   
   public static void bubbleSort2( int vet [ ] )
   
   {
      int aux, contbubble=0; 
      
      for ( int i = 0; i < vet.length - 1; i++ ){
         for ( int j = 0; j < vet.length-1 - i; j++ ){
         
            if (vet[ j ] > vet[ j+1]) {
               aux = vet [ j ]; 
               vet [ j ] = vet [ j+1]; 
               vet [ j+1] = aux; 
               contbubble += 3;
            }
         }
      }
      System.out.println ("\nAtribuições em bubble sort2 = " + contbubble + "\n");
   }

   

   /* Exercicio C 
	 * 
	 * Altere os três métodos de ordenação do exercício B para que eles RETORNEM agora a quantidade de 
    * COMPARAÇÕES realizadas com elementos do vetor. Verifique o que acontece em cada um dos 
    * casos, aumentando o número de elementos e verificando o tempo de execução.
	 */

   // Resposta:
   
   public static void selectionSort3(int v[]) {
   
      int compselec=0;
   			
      for(int i=0;i<v.length-1;i++){
         int menor=i;
         for(int j=i+1;j<v.length;j++){
            compselec++;
            if(v[menor] > v[j])
               menor = j;
         }
         int aux=v[i];
         v[i]=v[menor];
         v[menor]=aux;		
      }
      System.out.println ("\nComparações em selection sort3 = " + compselec + "\n");
   }

   public static void insertSort3(int vet [ ] )
   {
      int insert, compinsert=0;       
      
      for ( int i = 1; i < vet.length; i++ )
      {
         insert = vet [ i ]; 
         int moveItem = i; 
         
         while ( moveItem > 0 && vet [ moveItem - 1 ] > insert )
         {
            compinsert++;
            vet [ moveItem ] = vet [ moveItem - 1 ];
            moveItem--;
         }
      
         vet [ moveItem ] = insert;  
      } 
      System.out.println ("\nComparações em insertion sort3 = " + compinsert + "\n");
   
   }  
   
   public static void bubbleSort3( int vet [ ] )
   
   {
      int aux, compbubble=0; 
      
      for ( int i = 0; i < vet.length - 1; i++ ){
         for ( int j = 0; j < vet.length-1 - i; j++ ){
         
            compbubble++;
         
            if (vet[ j ] > vet[ j+1]) {
               aux = vet [ j ]; 
               vet [ j ] = vet [ j+1]; 
               vet [ j+1] = aux; 
            }
         }
      }
      System.out.println ("\nComparações em bubble sort3 = " + compbubble + "\n");
   }


   /* Exercicio D 
	 * 
	 * Implemente os três métodos novamente só que de forma invertida (começando a 
    * ordenação pelo final do vetor)
	 *	
    */
    
   // Resposta: 



   // Rotina principal para testar os métodos construídos

   public static void main(String[] args) 
   {
      int v1 [] = new int [50];
      // A próxima instrução preenche o vetor v com números aleatórios até 10000
      preencheAleatorio (v1, 10000);
      
      int v2 [] = new int [50];
      // Copia v1 em v2
      for(int i=0;i<50;i++) 
         v2[i]=v1[i];
      
      int v3 [] = new int [50];
      // Copia v1 em v3
      for(int i=0;i<50;i++) 
         v3[i]=v1[i];
         
      int v4 [] = new int [50];
      for(int i=0;i<50;i++) 
         v4[i]=v1[i];
         
      int v5 [] = new int [50];
      for(int i=0;i<50;i++) 
         v5[i]=v1[i];
         
      int v6 [] = new int [50];
      for(int i=0;i<50;i++) 
         v6[i]=v1[i];
         
      int v7 [] = new int [50];
      for(int i=0;i<50;i++) 
         v7[i]=v1[i];
         
      int v8 [] = new int [50];
      for(int i=0;i<50;i++) 
         v8[i]=v1[i];
         
      int v9 [] = new int [50];
      for(int i=0;i<50;i++) 
         v9[i]=v1[i];
         
           
      // A próxima instrução mostra todos os elementos do vetor sem o loop
      System.out.println(Arrays.toString(v1));
      // pega o valor em nano segundos  depois abater esse valor do valor final
      long t1 = System.nanoTime();
   	// coloque aqui a chamada do método a ser testado tipo: selectionSort(v)
      selectionSort(v1);
      // pega o valor em nano segundos para depois abater esse valor do valor final
      long t2 = System.nanoTime();
      // A próxima instrução mostra todos os elementos do vetor sem o loop
      System.out.println(Arrays.toString(v1));
      System.out.println ("\nTempo gasto selection sort = " + (t2 - t1) + " nanosegundos.\n");
         
      // A próxima instrução mostra todos os elementos do vetor sem o loop
      System.out.println(Arrays.toString(v2));
      // pega o valor em nano segundos para depois abater esse valor do valor final
      t1 = System.nanoTime();
   	// coloque aqui a chamada do método a ser testado tipo: insertSort(v)
      insertSort(v2);
      // pega o valor em nano segundos para depois abater esse valor do valor final
      t2 = System.nanoTime();
      // A próxima instrução mostra todos os elementos do vetor sem o loop
      System.out.println(Arrays.toString(v2));
      System.out.println ("\nTempo gasto insertion sort = " + (t2 - t1) + " nanosegundos.\n");
   
      // A próxima instrução mostra todos os elementos do vetor sem o loop
      System.out.println(Arrays.toString(v3));
      // pega o valor em nano segundos para depois abater esse valor do valor final
      t1 = System.nanoTime();
   	// coloque aqui a chamada do método a ser testado tipo: bubbleSort(v)
      bubbleSort(v3);
      // pega o valor em nano segundos para depois abater esse valor do valor final
      t2 = System.nanoTime();
      // A próxima instrução mostra todos os elementos do vetor sem o loop
      System.out.println(Arrays.toString(v3));
      System.out.println ("\nTempo gasto bubble sort = " + (t2 - t1) + " nanosegundos.\n");
      
      //RESPOSTAS:
      
      System.out.println ("\nRESPOSTAS:\n\nExercicio B:\n");
      
      //Exercicio B:
   
      System.out.println(Arrays.toString(v4));
      t1 = System.nanoTime();
      selectionSort2(v4);
      t2 = System.nanoTime();
      System.out.println(Arrays.toString(v4));
      System.out.println ("\nTempo gasto selection sort2 = " + (t2 - t1) + " nanosegundos.\n");
               
      System.out.println(Arrays.toString(v5));
      t1 = System.nanoTime();
      insertSort2(v5);
      t2 = System.nanoTime();
      System.out.println(Arrays.toString(v5));
      System.out.println ("\nTempo gasto insertion sort2 = " + (t2 - t1) + " nanosegundos.\n");
      
      System.out.println(Arrays.toString(v6));
      t1 = System.nanoTime();
      bubbleSort2(v6);
      t2 = System.nanoTime();
      System.out.println(Arrays.toString(v6));
      System.out.println ("\nTempo gasto bubble sort2 = " + (t2 - t1) + " nanosegundos.\n");
       
      //Exercicio C:
      System.out.println ("\nExercicio C:\n");
   
      System.out.println(Arrays.toString(v7));
      t1 = System.nanoTime();
      selectionSort3(v7);
      t2 = System.nanoTime();
      System.out.println(Arrays.toString(v7));
      System.out.println ("\nTempo gasto selection sort3 = " + (t2 - t1) + " nanosegundos.\n");
               
      System.out.println(Arrays.toString(v8));
      t1 = System.nanoTime();
      insertSort3(v8);
      t2 = System.nanoTime();
      System.out.println(Arrays.toString(v8));
      System.out.println ("\nTempo gasto insertion sort3 = " + (t2 - t1) + " nanosegundos.\n");
      
      System.out.println(Arrays.toString(v9));
      t1 = System.nanoTime();
      bubbleSort3(v9);
      t2 = System.nanoTime();
      System.out.println(Arrays.toString(v9));
      System.out.println ("\nTempo gasto bubble sort3 = " + (t2 - t1) + " nanosegundos.\n");
   
      
   }

}
