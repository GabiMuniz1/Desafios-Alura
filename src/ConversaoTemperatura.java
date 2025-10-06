public class ConversaoTemperatura {
    //Desafio Alura: Conversão de temperaturas
    public static void main (String[] args){
        int c = 30;

        // conversão para Fahrenheit com casas decimais
        double fahrenheit = (c * 1.8) + 32;
        System.out.println(String.format(" O valor de %d°C fica %.2f°F", c, fahrenheit));

        //conversão inteira (sem casas decimais)
        int fahrenheitInteiro = (int) fahrenheit;
        System.out.println("Valor sem casas decimais: "+ fahrenheitInteiro + "°F");

    }
}
