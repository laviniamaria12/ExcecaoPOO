public class AppFinanceiro {

    
    public double calcularDivisao(double a, double b) {
        try {
            if (b == 0) {
                
                throw new ArithmeticException("Tentativa de divisão por zero.");
            }
            
            double resultado = a / b;
            System.out.println("Resultado da divisão (" + a + "/" + b + "): " + resultado);
            return resultado;
            
        } catch (ArithmeticException e) {
            System.out.println("Erro na operação de divisão: " + e.getMessage());
            return 0.0; 
        }
    }

    
    public static void main(String[] args) {
        AppFinanceiro app = new AppFinanceiro();
        CadastroCliente cadastro = new CadastroCliente();

        
        System.out.println("--- Teste 1: Divisão ---");
        try {
            
            app.calcularDivisao(100, 10);
            
            
            app.calcularDivisao(50, 0); 
            
        } finally {
            
            System.out.println("Operação finalizada com sucesso.");
        }

        System.out.println("\n--- Teste 2: Cadastro de Cliente ---");
        
        
        try {
            cadastro.cadastrar("Carlos Silva", 35);
        } catch (DadosInvalidosException e) {
            System.out.println("Falha no cadastro: " + e.getMessage());
        }

        
        try {
            cadastro.cadastrar("Ana Paula", 17);
        } catch (DadosInvalidosException e) {
            System.out.println("Falha no cadastro: " + e.getMessage());
        }

        
        try {
            cadastro.cadastrar(null, 25);
        } catch (DadosInvalidosException e) {
            System.out.println("Falha no cadastro: " + e.getMessage());
        }

       
        try {
            cadastro.cadastrar("  ", 40); 
        } catch (DadosInvalidosException e) {
            System.out.println("Falha no cadastro: " + e.getMessage());
        }
    }
}