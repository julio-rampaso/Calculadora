import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        // Ignorar args para evitar aviso
        if (args.length > 0) {}
        String input1 = JOptionPane.showInputDialog("Digite o primeiro número: \n");
        if (input1 == null) return;// se o usuário cancelar, sai do progama
        double n1 = Double.parseDouble(input1);
        String input2 = JOptionPane.showInputDialog("Digite o segundo número");
        if (input2 == null) return; // se o usuário cancelar, sai do progama
        double n2 = Double.parseDouble(input2);
        String op = JOptionPane.showInputDialog("Escolha o operador (+, -, /, *): ");
        if (op == null) return; // se o usuário cancelar, sai do progama
        double resultado = 0;
        switch(op)  {
            case "+":
                resultado = n1 + n2;
                break;
            case "-":
                resultado = n1 - n2;
                break;
            case "*":
                resultado = n1 * n2;
                break;
            case "/":
                if (n2 != 0) {
                    resultado = n1 / n2;
                } else {
                    JOptionPane.showMessageDialog(null, "Erro: Divisão por zero!");
                    return;
                }
                break;
            default:
                JOptionPane.showMessageDialog(null, "Operação Inválida!");
                break;

        }

        JOptionPane.showMessageDialog(null, "Resultado: " + n1 + " " + op + " " + n2 + " = " + resultado);
    }
}