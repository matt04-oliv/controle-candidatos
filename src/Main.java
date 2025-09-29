import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira o primeiro número: ");
        int parUm = scanner.nextInt();
        System.out.println("Insira o segundo número: ");
        int parDois = scanner.nextInt();

        try {
            Contagem contagem = new Contagem();
            contagem.Contar(parUm, parDois);
        } catch (ParametrosInvalidosException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        scanner.close();
    }
}