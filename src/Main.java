public class Main {

    public static void main(String[] args) {
        
        System.out.println("Iniciando o teste de conexão...");
        
        
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();

        
        boolean conectou = conexaoSQLite.conectar();

        if (conectou) {
            System.out.println("TESTE OK: Conexão bem-sucedida!");
            
            
            conexaoSQLite.desconectar();
        } else {
            System.err.println("TESTE FALHOU: Não foi possível conectar.");
        }
        
        System.out.println("Fim do teste de conexão.");
    }
}