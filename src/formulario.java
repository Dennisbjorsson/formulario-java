
import java.util.Scanner;

public class formulario {
    public static void main(String[] args) {

        System.out.println("Bem vindo(a)");

        Scanner scanner= new Scanner(System.in);

        System.out.println("Digite seu nome completo:");
        String nome = scanner.nextLine();

        System.out.println("Digite seu CPF:");
        String cpf = scanner.nextLine();

        System.out.println("Sua idade:");
        int idade = scanner.nextInt();

        System.out.println("Digite seu peso:");
        double peso = scanner.nextDouble();

        System.out.println("Sua altura:");
        double altura = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("Qual é seu estado civil? :");
        String estadoCivil = scanner.nextLine();

        scanner.close();

    }
}
