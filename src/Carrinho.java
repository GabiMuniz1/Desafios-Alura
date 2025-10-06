public class Carrinho {
    public static void main (String[] args){
        double precoProdutos = 9.14;
        int quantidadeProduto = 7;

        double valorTotal = precoProdutos * quantidadeProduto;
        System.out.println(String.format("O valor total da compra é: R$ %.2f", valorTotal));
    }
}
