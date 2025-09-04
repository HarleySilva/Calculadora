import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Conta de Soma, Subtração, Multiplicação ou Divisão? ");
        String tipodaconta = scanner.nextLine();

        if (tipodaconta.equals("Soma")) {
            System.out.println("Digite um numero: ");
            int n1 = scanner.nextInt();

            System.out.println("Digite o segundo numero: ");
            int n2 = scanner.nextInt();

            int soma = n1+n2;

            System.out.format("%d + %d = %d", n1, n2, soma);

        } else if (tipodaconta.equals("Subtração")) {
            System.out.println("Digite um numero: ");
            int n1 = scanner.nextInt();

            System.out.println("Digite o segundo numero: ");
            int n2 = scanner.nextInt();

            int subtracao = n1 - n2;

            System.out.format("%d + %d = %d", n1, n2, subtracao);

        } else if (tipodaconta.equals("Multiplicação")) {
            System.out.println("Digite um numero: ");
            int n1 = scanner.nextInt();

            System.out.println("Digite o segundo numero: ");
            int n2 = scanner.nextInt();

            int multip = n1 * n2;

            System.out.format("%d + %d = %d", n1, n2 , multip);
        }
        else if (tipodaconta.equals("Divisão")) {
            System.out.println("Digite um numero: ");
            float n1 = scanner.nextFloat();

            System.out.println("Digite o segundo numero: ");
            float n2 = scanner.nextFloat();

            float div = n1 / n2;

            System.out.format("%.1f + %.1f = %.1f", n1, n2, div);

        }
    }
}