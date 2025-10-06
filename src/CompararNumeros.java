import java.util.Scanner;

public class CompararNumeros {
    public static void main(String[] args) {

        Scanner Leia = new Scanner(System.in);
        int quantidadeDeVezes = 0;

        int a = 0;
        int b = 0;

        System.out.println("Digite o primeiro numero: ");
        a = Leia.nextInt();

        System.out.println("Digite o segundo numero: ");
        b = Leia.nextInt();

        if ( a == b){
            System.out.println("O número " + a + " e " + b +" são iguais");
        } else if (a > b){
            System.out.println("O número " + a + " é maior que " + b);
        } else {
            System.out.println("O número " + a + " é menor que " + b);
        }

        Leia.close();
    }
}
