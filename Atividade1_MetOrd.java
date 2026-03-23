import java.util.Random;

public class Atividade1_MetOrd {

    // Método Bubble Sort
    public static void bubbleSort(int[] vetor){
        for(int i = 0; i < vetor.length - 1; i++){
            for(int j = 0; j < vetor.length - 1 - i; j++){

                if(vetor[j] > vetor[j + 1]){
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                }

            }
        }
    }

    // Método Selection Sort
    public static void selectionSort(int[] vetor){
        for(int i = 0; i < vetor.length - 1; i++){
            int menor = i;
            for(int j = i + 1; j < vetor.length; j++){
                if(vetor[j] < vetor[menor]){
                    menor = j;
                }
            }
            int temp = vetor[i];
            vetor[i] = vetor[menor];
            vetor[menor] = temp;
        }
    }

    // Método Inserção Direta
    public static void insertionSort(int[] vetor){
        for(int i = 1; i < vetor.length; i++){
            int aux = vetor[i];
            int j = i - 1;
            while(j >= 0 && vetor[j] > aux){
                vetor[j + 1] = vetor[j];
                j--;
            }
            vetor[j + 1] = aux;
        }
    }

    // Gerar vetor aleatório
    public static int[] gerarAleatorio(int tamanho){
        Random r = new Random();
        int[] vetor = new int[tamanho];
        for(int i = 0; i < tamanho; i++){
            vetor[i] = r.nextInt(1000);
        }
        return vetor;
    }

    // Copiar vetor
    public static int[] copiarVetor(int[] vetor){
        int[] novo = new int[vetor.length];
        for(int i = 0; i < vetor.length; i++){
            novo[i] = vetor[i];
        }
        return novo;
    }

    public static void main(String[] args){

        int[] aleatorio = gerarAleatorio(1000);

        int[] ordenado = copiarVetor(aleatorio);
        bubbleSort(ordenado);

        int[] invertido = copiarVetor(ordenado);
        for(int i = 0; i < invertido.length / 2; i++){
            int temp = invertido[i];
            invertido[i] = invertido[invertido.length - 1 - i];
            invertido[invertido.length - 1 - i] = temp;
        }

        // Testes
        testar("Bubble Sort", aleatorio, ordenado, invertido, 1);
        testar("Selection Sort", aleatorio, ordenado, invertido, 2);
        testar("Insertion Sort", aleatorio, ordenado, invertido, 3);
    }

    public static void testar(String nome, int[] a, int[] o, int[] i, int tipo){
        System.out.println("\n" + nome);
        long inicio, fim;
        int[] v;

        // Aleatório
        v = copiarVetor(a);
        inicio = System.nanoTime();     //nanoTime = (mede o tempo de execução)
        if(tipo == 1) bubbleSort(v);
        if(tipo == 2) selectionSort(v);
        if(tipo == 3) insertionSort(v);
        fim = System.nanoTime();
        System.out.println("Aleatorio: " + (fim - inicio));
        //nanoTime = (mede o tempo de execução)

        // Ordenado
        v = copiarVetor(o);
        inicio = System.nanoTime();
        if(tipo == 1) bubbleSort(v);
        if(tipo == 2) selectionSort(v);
        if(tipo == 3) insertionSort(v);
        fim = System.nanoTime();
        System.out.println("Ordenado: " + (fim - inicio));

        // Invertido
        v = copiarVetor(i);
        inicio = System.nanoTime();
        if(tipo == 1) bubbleSort(v);
        if(tipo == 2) selectionSort(v);
        if(tipo == 3) insertionSort(v);
        fim = System.nanoTime();
        System.out.println("Invertido: " + (fim - inicio));
    }
}