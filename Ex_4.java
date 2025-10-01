import java.util.Scanner;
public class Ex_4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Entrada dos dados
        System.out.print("Digite o código da operação (1=perímetro, 2=área, 3=volume): ");
        int operacao = scanner.nextInt();

        System.out.print("Digite o raio: ");
        double raio = scanner.nextDouble();

        // Verificação da operação
        switch (operacao) {
            case 1: // perímetro do círculo
                double perimetro = 2 * Math.PI * raio;
                System.out.println("Perímetro do círculo = " + perimetro);
                break;
            case 2: // área do círculo
                double area = Math.PI * Math.pow(raio, 2);
                System.out.println("Área do círculo = " + area);
                break;
            case 3: // volume da esfera
                double volume = (4.0 / 3.0) * Math.PI * Math.pow(raio, 3);
                System.out.println("Volume da esfera = " + volume);
                break;
            default: // código inválido
                System.out.println("Erro: código da operação inválido.");
        }

        scanner.close();
    }
}
