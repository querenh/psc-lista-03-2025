import java.util.Scanner;

public class Ex_2 {

    public static void main(String[] args) {
        // Declarando as variáveis
        double valorCompra;
        double valorPago;
        Scanner scanner = new Scanner(System.in);
        
        // Solicitando os números ao usuário
        System.out.println("Digite o valor da compra: R$ ");
        Scanner scValor = new Scanner(System.in);
        valorCompra = scValor.nextDouble();

        // Solicitando o valor a ser pago
        System.out.println("Digite o valor a ser pago: R$ ");
        Scanner scPagamento = new Scanner(System.in);
        valorPago = scPagamento.nextDouble();

        // Verificando se o valor pago é suficiente
        if (valorPago < valorCompra) {
            System.out.println("A quantia paga é insuficiente para realizar a compra!");
        } else {
            double troco = valorPago - valorCompra;
            System.out.println("\nO troco a ser devolvido: R$ " + troco);

        // Notas disponíveis
            double [] notasAceitas = {50.00 + 20.00 + 10.00 + 5.00 + 2.00 + 1.00};

        // Calculando o troco em notas
            for (double notas : notasAceitas) {
                if (troco >= notas) {
                    int quantidadeNotas = (int) (troco / notas);
                    troco -= quantidadeNotas * notas;
                    System.out.println("Notas de R$ " + notas + ": " + quantidadeNotas);

                    scPagamento.close();
                    scValor.close();
                    scanner.close();    
                    }
                }
            }







    }
}
