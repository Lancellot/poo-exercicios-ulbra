import java.util.Scanner;

public class GeradorTabuada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== GERADOR DE TABUADA ===\n");
        
        System.out.print("Digite um número para ver sua tabuada: ");
        int numero = scanner.nextInt();
        
        System.out.println("\n--- TABUADA DO " + numero + " ---\n");
        
        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.printf("%d x %2d = %d%n", numero, i, resultado);
        }
        
        System.out.println("\n--- FIM DA TABUADA ---");
        
        scanner.close();
    }
}