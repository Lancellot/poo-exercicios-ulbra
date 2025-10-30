import java.util.Scanner;

public class CalculadoraAposentadoria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== CALCULADORA DE APOSENTADORIA ===\n");
        
        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();
        
        System.out.print("Digite seu sexo (M/F): ");
        char sexo = scanner.next().toUpperCase().charAt(0);
        
        System.out.print("Digite seus anos de contribuição: ");
        int anosContribuicao = scanner.nextInt();
        
        // Regras de aposentadoria
        int idadeMinima = (sexo == 'M') ? 65 : 62;
        int tempoContribuicaoMinimo = (sexo == 'M') ? 35 : 30;
        
        boolean aposentadoriaPorIdade = (idade >= idadeMinima && anosContribuicao >= 15);
        boolean aposentadoriaPorTempo = (anosContribuicao >= tempoContribuicaoMinimo);
        
        System.out.println("\n--- ANÁLISE DE APOSENTADORIA ---");
        System.out.println("Sexo: " + (sexo == 'M' ? "Masculino" : "Feminino"));
        System.out.println("Idade atual: " + idade + " anos");
        System.out.println("Anos de contribuição: " + anosContribuicao + " anos");
        
        if (aposentadoriaPorIdade || aposentadoriaPorTempo) {
            System.out.println("\n✓ VOCÊ JÁ PODE SE APOSENTAR!");
            
            if (aposentadoriaPorIdade) {
                System.out.println("  - Por idade (idade >= " + idadeMinima + " anos e contribuição >= 15 anos)");
            }
            if (aposentadoriaPorTempo) {
                System.out.println("  - Por tempo de contribuição (" + tempoContribuicaoMinimo + " anos)");
            }
        } else {
            System.out.println("\n✗ Você ainda NÃO pode se aposentar.");
            System.out.println("\nPara se aposentar, você precisa de:");
            
            int anosFaltamIdade = idadeMinima - idade;
            int anosFaltamContribIdade = 15 - anosContribuicao;
            int anosFaltamContribTempo = tempoContribuicaoMinimo - anosContribuicao;
            
            System.out.println("\nAposentadoria por IDADE:");
            if (anosFaltamIdade > 0) {
                System.out.println("  - Faltam " + anosFaltamIdade + " anos de idade");
            }
            if (anosFaltamContribIdade > 0) {
                System.out.println("  - Faltam " + anosFaltamContribIdade + " anos de contribuição");
            }
            
            System.out.println("\nAposentadoria por TEMPO DE CONTRIBUIÇÃO:");
            if (anosFaltamContribTempo > 0) {
                System.out.println("  - Faltam " + anosFaltamContribTempo + " anos de contribuição");
            }
        }
        
        scanner.close();
    }
}