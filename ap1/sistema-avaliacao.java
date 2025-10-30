import javax.swing.JOptionPane;

public class SistemaAvaliacao {
    public static void main(String[] args) {
        String nota1Str = JOptionPane.showInputDialog(
            null,
            "Digite a nota da primeira prova (0-10):",
            "Sistema de Avaliação",
            JOptionPane.QUESTION_MESSAGE
        );
        
        String nota2Str = JOptionPane.showInputDialog(
            null,
            "Digite a nota da segunda prova (0-10):",
            "Sistema de Avaliação",
            JOptionPane.QUESTION_MESSAGE
        );
        
        String notaTrabalhoStr = JOptionPane.showInputDialog(
            null,
            "Digite a nota do trabalho (0-10):",
            "Sistema de Avaliação",
            JOptionPane.QUESTION_MESSAGE
        );
        
        double nota1 = Double.parseDouble(nota1Str);
        double nota2 = Double.parseDouble(nota2Str);
        double notaTrabalho = Double.parseDouble(notaTrabalhoStr);
        
        double media = (nota1 + nota2 + notaTrabalho) / 3;
        String situacao = media >= 6 ? "APROVADO" : "REPROVADO";
        int tipoMensagem = media >= 6 ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE;
        
        String mensagem = String.format(
            "=== RESULTADO FINAL ===\n\n" +
            "Nota Prova 1: %.2f\n" +
            "Nota Prova 2: %.2f\n" +
            "Nota Trabalho: %.2f\n\n" +
            "Média Final: %.2f\n" +
            "Situação: %s",
            nota1, nota2, notaTrabalho, media, situacao
        );
        
        JOptionPane.showMessageDialog(
            null,
            mensagem,
            "Resultado da Avaliação",
            tipoMensagem
        );
    }
}