import java.util.Scanner;

public class SistemaLogin {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        final String LOGIN_CORRETO = "java8";
        final String SENHA_CORRETA = "java8";
        final int MAX_TENTATIVAS = 3;
        
        System.out.println("=== SISTEMA DE LOGIN ===\n");
        
        boolean acessoPermitido = false;
        
        for (int tentativa = 1; tentativa <= MAX_TENTATIVAS; tentativa++) {
            System.out.println("Tentativa " + tentativa + " de " + MAX_TENTATIVAS);
            
            System.out.print("Login: ");
            String login = scanner.nextLine();
            
            System.out.print("Senha: ");
            String senha = scanner.nextLine();
            
            if (login.equals(LOGIN_CORRETO) && senha.equals(SENHA_CORRETA)) {
                acessoPermitido = true;
                System.out.println("\n✓ LOGIN REALIZADO COM SUCESSO!");
                System.out.println("Bem-vindo ao sistema!");
                break;
            } else {
                int tentativasRestantes = MAX_TENTATIVAS - tentativa;
                
                if (tentativasRestantes > 0) {
                    System.out.println("\n✗ ERRO: Login ou senha incorretos!");
                    
                    if (!login.equals(LOGIN_CORRETO) && !senha.equals(SENHA_CORRETA)) {
                        System.out.println("Login e senha estão incorretos.");
                    } else if (!login.equals(LOGIN_CORRETO)) {
                        System.out.println("Login incorreto.");
                    } else {
                        System.out.println("Senha incorreta.");
                    }
                    
                    System.out.println("Você tem " + tentativasRestantes + " tentativa(s) restante(s).\n");
                }
            }
        }
        
        if (!acessoPermitido) {
            System.out.println("\n✗ ACESSO NEGADO!");
            System.out.println("Número máximo de tentativas excedido.");
            System.out.println("Seu acesso foi bloqueado por segurança.");
        }
        
        scanner.close();
    }
}