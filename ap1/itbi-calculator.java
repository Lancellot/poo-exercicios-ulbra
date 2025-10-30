import javax.swing.JOptionPane;

public class CalculadoraITBI {
    public static void main(String[] args) {
        String valorTransacaoStr = JOptionPane.showInputDialog(
            null,
            "Digite o valor de transação do imóvel (R$):",
            "Calculadora de ITBI",
            JOptionPane.QUESTION_MESSAGE
        );
        
        String valorVenalStr = JOptionPane.showInputDialog(
            null,
            "Digite o valor venal do imóvel (R$):",
            "Calculadora de ITBI",
            JOptionPane.QUESTION_MESSAGE
        );
        
        String porcentagemStr = JOptionPane.showInputDialog(
            null,
            "Digite a porcentagem do ITBI (%):",
            "Calculadora de ITBI",
            JOptionPane.QUESTION_MESSAGE
        );
        
        double valorTransacao = Double.parseDouble(valorTransacaoStr);
        double valorVenal = Double.parseDouble(valorVenalStr);
        double porcentagem = Double.parseDouble(porcentagemStr);
        
        double maiorValor = Math.max(valorTransacao, valorVenal);
        double valorITBI = maiorValor * (porcentagem / 100);
        
        String mensagem = String.format(
            "=== CÁLCULO DO ITBI ===\n\n" +
            "Valor de transação: R$ %.2f\n" +
            "Valor venal: R$ %.2f\n" +
            "Maior valor (base de cálculo): R$ %.2f\n" +
            "Alíquota do ITBI: %.2f%%\n\n" +
            "Valor do ITBI a pagar: R$ %.2f",
            valorTransacao, valorVenal, maiorValor, porcentagem, valorITBI
        );
        
        JOptionPane.showMessageDialog(
            null,
            mensagem,
            "Resultado do ITBI",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}