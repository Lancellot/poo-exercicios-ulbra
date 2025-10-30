import java.util.Scanner;

public class CircuitoResistencias {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== CIRCUITO DE RESISTÊNCIAS EM SÉRIE ===\n");
        
        double[] resistencias = new double[4];
        
        for (int i = 0; i < 4; i++) {
            System.out.print("Digite o valor da resistência " + (i + 1) + " (Ω): ");
            resistencias[i] = scanner.nextDouble();
        }
        
        // Calcula resistência equivalente (soma em série)
        double resistenciaEquivalente = 0;
        for (double r : resistencias) {
            resistenciaEquivalente += r;
        }
        
        // Encontra maior e menor resistência
        double maior = resistencias[0];
        double menor = resistencias[0];
        
        for (int i = 1; i < resistencias.length; i++) {
            if (resistencias[i] > maior) {
                maior = resistencias[i];
            }
            if (resistencias[i] < menor) {
                menor = resistencias[i];
            }
        }
        
        System.out.println("\n--- RESULTADOS DO CIRCUITO ---");
        System.out.println("Resistências informadas:");
        for (int i = 0; i < resistencias.length; i++) {
            System.out.printf("  R%d = %.2f Ω%n", (i + 1), resistencias[i]);
        }
        
        System.out.printf("\nResistência Equivalente (Req): %.2f Ω%n", resistenciaEquivalente);
        System.out.printf("Maior Resistência: %.2f Ω%n", maior);
        System.out.printf("Menor Resistência: %.2f Ω%n", menor);
        
        scanner.close();
    }
}