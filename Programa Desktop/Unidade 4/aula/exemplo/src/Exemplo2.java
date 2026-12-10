public class Exemplo2 {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3};
        try {
            System.out.println(numeros[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Captura de exceção.");
        } finally {
            System.out.println("Bloco finally executado.");
        }
        System.out.println("Programa continua...");
    }
}