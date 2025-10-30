import java.util.Scanner;

public class CalculadoraDesconto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== CALCULADORA DE DESCONTO ===");
        
        System.out.print("Digite o valor do produto: R$ ");
        double valorProduto = scanner.nextDouble();
        
        System.out.print("Digite a porcentagem de desconto: ");
        double porcentagemDesconto = scanner.nextDouble();
        
        double valorDesconto = valorProduto * (porcentagemDesconto / 100);
        double precoFinal = valorProduto - valorDesconto;
        
        System.out.println("\n--- RESULTADO ---");
        System.out.printf("Valor original: R$ %.2f%n", valorProduto);
        System.out.printf("Desconto (%.1f%%): R$ %.2f%n", porcentagemDesconto, valorDesconto);
        System.out.printf("Preço final: R$ %.2f%n", precoFinal);
        
        scanner.close();
    }
}