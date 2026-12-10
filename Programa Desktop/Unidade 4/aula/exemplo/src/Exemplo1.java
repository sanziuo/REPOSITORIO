
public class Exemplo1{
    public static void main(String[] args) {
        try {
        int n = 10;
        int m = 0;   
            System.out.println("A divisão de n por m é igual a: " + (n/m));
        } catch (ArithmeticException e) {
            System.out.println("Erro: Divisão por zero (0)!");
        }
    }
}