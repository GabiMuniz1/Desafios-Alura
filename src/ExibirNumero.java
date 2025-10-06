import java.util.Scanner;

public class ExibirNumero {
    public static void main(String[] args) {

        Scanner Leitura = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int numero = Leitura.nextInt();

        if (numero < 0){
            System.out.println("É um número negativo");

        } else {
            System.out.println("É um número positivo");
        }
    }
}
