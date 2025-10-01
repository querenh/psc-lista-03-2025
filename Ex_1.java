import java.util.Scanner;

public class Ex_1 {
    public static void main(String[] args) {
        // Declarando as variáveis
        int n1, n2, n3;
        double maior, menor, mediaAritmetica;

        // Solicitando os números ao usuário
        System.out.println("Digite o primeiro número: ");
        Scanner scn1 = new Scanner(System.in);
        n1 = scn1.nextInt();

        System.out.println("Digite o segundo número: ");
        Scanner scn2 = new Scanner(System.in);
        n2 = scn2.nextInt();

        System.out.println("Digite o terceiro número: " );
        Scanner scn3 = new Scanner(System.in);
        n3 = scn3.nextInt();

        // Calculando o maior número
        maior = n1 > n2 ? n1 : n2;
        maior = maior > n3 ? maior : n3;
        
        // Calculando o menor número
        menor = n1 < n2 ? n1 : n2;
        menor = menor < n3 ? menor : n3;

        // Calculando a média aritmética
        mediaAritmetica = (n1 + n2 + n3) / 3.0;

        // Exibindo os resultados
        System.out.println("O maior número é: " + maior);
        System.out.println("O menor número é: " + menor);
        System.out.println("A média aritmética é: " + mediaAritmetica);

        // Fechando os Scanners
        scn1.close();
        scn2.close();
        scn3.close();


    }

    
}
