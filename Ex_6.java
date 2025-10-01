import java.util.Scanner;
import java.util.Random;
public class Ex_6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Entrada dos dois números inteiros
        System.out.print("Digite o primeiro número inteiro: ");
        int n1 = scanner.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int n2 = scanner.nextInt();

        // Identificação do menor e maior
        int menor = Math.min(n1, n2);
        int maior = Math.max(n1, n2);

        // Sorteio de um número entre menor e maior (inclusive)
        int sorteado = random.nextInt(maior - menor + 1) + menor;

        // Verificação par ou ímpar
        if (sorteado % 2 == 0) {
            System.out.println("Número sorteado: " + sorteado + " → Ele é PAR.");
        } else {
            System.out.println("Número sorteado: " + sorteado + " → Ele é ÍMPAR.");
        }

        scanner.close();
    }

}
