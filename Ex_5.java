import java.util.Scanner;

public class Ex_5 {
    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        // Entrada dos números
        System.out.print("Digite o primeiro número: ");
        double num1 = scanner.nextDouble();

        System.out.print("Digite o segundo número: ");
        double num2 = scanner.nextDouble();

        // Entrada da operação
        System.out.print("Digite a operação (+, -, *, /, ^): ");
        String op = scanner.next();

        double resultado;

        // Escolha da operação
        switch (op) {
            case "+":
                resultado = num1 + num2;
                System.out.println("Resultado = " + resultado);
                break;
            case "-":
                resultado = num1 - num2;
                System.out.println("Resultado = " + resultado);
                break;
            case "*":
                resultado = num1 * num2;
                System.out.println("Resultado = " + resultado);
                break;
            case "/":
                if (num2 == 0) {
                    System.out.println("Erro: divisão por zero não é permitida.");
                } else {
                    resultado = num1 / num2;
                    System.out.println("Resultado = " + resultado);
                }
                break;
            case "^":
                resultado = Math.pow(num1, num2);
                System.out.println("Resultado = " + resultado);
                break;
            default:
                System.out.println("Erro: símbolo da operação inválido.");
        }

        scanner.close();
    }
    
}
