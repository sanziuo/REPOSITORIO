public class Array1 {
    //declaração de variáveis do tipo array
    static int[] notas = {10, 8, 6, 9};
    public static void main(String[] args) {
        double somatoria = notas[0] + notas[1] + notas[2] + notas[3];
        //inicialização das variáveis

        int tam = notas.length;

        System.out.println("Notas: " + java.util.Arrays.toString(notas));
        System.out.println("Média: " + somatoria/4);

        System.out.println("Tamanho do array: " + tam);
        somatoria=0;
        for (int i = 0; i < tam; i++) {
            System.out.println("Nota " + (i+1) + ": " + notas[i]);
            somatoria += notas[i];
        }
        System.out.println("Somatória: " + somatoria);
        System.out.println("Média: " + somatoria/tam);

    }
}
