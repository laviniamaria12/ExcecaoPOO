public class CadastroCliente {

    public void cadastrar(String nome, int idade) throws DadosInvalidosException {
        
        if (nome == null || nome.trim().isEmpty()) {
            throw new DadosInvalidosException("Dados inválidos: O nome não pode ser nulo ou vazio.");
        }
        
        
        if (idade < 18) {
            throw new DadosInvalidosException("Dados inválidos: O cliente deve ter 18 anos ou mais. Idade fornecida: " + idade);
        }
        
        
        System.out.println("Cliente cadastrado com sucesso: " + nome + ", " + idade + " anos.");
    }
}
