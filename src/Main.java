import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int tamanho = 10;
        String caracter = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" +
                "abcdefghijklmnopqrstuvwzyz"+
                "0123456789" +
                "!@#$%&*";

        Random random = new Random();
        StringBuilder senha = new StringBuilder();

        for (int i = 0; i < tamanho; i++){
            int indice = random.nextInt(caracter.length());
            senha.append(caracter.charAt(indice));
        }
        System.out.println(" Senha: "  + senha);
    }
}