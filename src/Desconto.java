public class Desconto {
    public static void main (String[] args){
        double precoOriginal = 42.95;
        double percentualDesconto = 10;

        double valorDoDesconto = precoOriginal * (percentualDesconto / 100);
        double valorFinal = precoOriginal - valorDoDesconto;

        System.out.println(String.format("O preço com desconto é: R$%.2f", valorFinal));
    }
}
