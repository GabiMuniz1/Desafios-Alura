public class ConverterDinheiro {
    public static void main(String[] args){

        double valorEmDolares = 328.43;
        double cotacaoDolar = 4.94;

        double calcularConversao = valorEmDolares * cotacaoDolar;
        System.out.println(String.format("O valor total da conversão foi de: %.2f", calcularConversao));
    }
}
