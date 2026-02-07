
public class Principal2 {

    public void sort(int c[]) {
        java.util.Arrays.sort(c);
    }
    
    public void bubblesort(int c[], int n) {
        int troca = 1;
        int m = n - 1;
        int k = 1;
        int ch;
        while (troca == 1) {
            troca = 0;
            for (int i = 0; i < m; i++) {
                if (c[i] > c[i + 1]) { //troca
                    ch = c[i];
                    c[i] = c[i + 1];
                    c[i + 1] = ch;
                    k = i;  //posicao da ultima troca
                    troca = 1; //sinaliza ocorrência da troca
                }
            }
            m = k; //vetor ja ordenado de m+1 ate n
        }
    }

    /**
     * Classifica um vetor de tamanho quantidade com valores de 0 até intervalo usando o método específicado em tipo.
     * @param quantidade Quantidade de elementos no vetor.
     * @param intervalo Intervalo de valores a ser utilizado para gerar o vetor.
     * @param tipo Tipo do método utilizado para classificaro vetor.
     */
    public void classificar(int quantidade, int intervalo, int tipo) {
        int x[] = new int[quantidade];
        int n = quantidade;
        java.util.Random random = new java.util.Random();
        for (int i = 0; i < n; i++) {
            //Gera numeros aleatórios
            x[i] = random.nextInt(intervalo + 1);
        }

        System.out.println(">>> BubbleSort <<<");
        System.out.println("Original: ");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + " - " + x[i]);
        }

        //Utiliza o método Bubblesort
        if (tipo == 1) {
            int y[] = x.clone();
            bubblesort(y, n);
        } else {
            //Utiliza o método sort de Array
            int y[] = x.clone();
            sort(y);
        }

        System.out.println("Depois: ");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + " - " + x[i]);
        }
    }
    
    public static void main(String args[]) {
        new Principal2().classificar(100, 100, 1);
    }
}
