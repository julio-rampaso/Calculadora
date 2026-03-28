import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        System.out.println("Bem-vindo a sua calculadora basica!");

        System.out.print("Digite o primeiro número: ");
        double numero1 = leitor.nextDouble();
        
        System.out.print("Digite o segundo número: ");
        double numero2 = leitor.nextDouble();
        
        System.out.print("Digite a operação (+, -, *, /): ");
        String operacao = leitor.next();
        
        double resultado = 0;
        switch(operacao) {
            case "+":
                resultado = numero1 + numero2;
                break;
            case "-":
                resultado = numero1 - numero2;
                break;
            case "*":
                resultado = numero1 * numero2;
                break;
            case "/":
                if (numero2 != 0) {
                    resultado = numero1 / numero2;
                } else {
                    System.out.println("Erro: Divisão por zero!");
                    return;
                }
                break;
            default:
                System.out.println("Operação inválida!");
                return;
        }
        
        System.out.println("Resultado: " + numero1 + " " + operacao + " " + numero2 + " = " + resultado);
        leitor.close();
    }
}
