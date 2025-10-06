public class MediaDecimal {
    public static void main (String[] args){
        int a = 14;
        int b = 36;

       //Existe precedências de operações, sem o parenteses o código iria começar pela divisão e o valor estaria incorreto
       int media = (a + b)/2;
        System.out.println(media);
    }
}
