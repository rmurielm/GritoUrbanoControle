import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoSQLite {

    private Connection conexao;

    
    public boolean conectar() {
        try {
            
            String url = "jdbc:sqlite:grito_urbano.db";
            
           
            this.conexao = DriverManager.getConnection(url);
            
            System.out.println("Conexão estabelecida com o banco de dados!");
            
          
            this.criarTabelas();
            
            return true;
            
        } catch (SQLException e) {
            System.err.println("Erro ao conectar ao banco de dados: " + e.getMessage());
            return false;
        }
    }

    
    public boolean desconectar() {
        try {
            if (this.conexao != null && !this.conexao.isClosed()) {
                this.conexao.close();
                System.out.println("Desconectado do banco de dados.");
            }
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao desconectar: " + e.getMessage());
            return false;
        }
    }

 
    public Connection getConexao() {
        return this.conexao;
    }

    
    private void criarTabelas() {
        
        
        String sqlMarcas = "CREATE TABLE IF NOT EXISTS Marcas ("
                + "id_marca INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome_marca TEXT NOT NULL UNIQUE"
                + ");";
        
        
        String sqlSubcategorias = "CREATE TABLE IF NOT EXISTS Subcategorias ("
                + "id_subcategoria INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nome_subcategoria TEXT NOT NULL UNIQUE"
                + ");";

        
        String sqlRegistros = "CREATE TABLE IF NOT EXISTS RegistrosCompra ("
                + "id_registro INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "data_compra TEXT NOT NULL,"
                + "id_marca INTEGER NOT NULL,"
                + "id_subcategoria INTEGER NOT NULL,"
                + "quantidade INTEGER NOT NULL,"
                + "valor_custo_total REAL NOT NULL,"
                + "FOREIGN KEY (id_marca) REFERENCES Marcas (id_marca),"
                + "FOREIGN KEY (id_subcategoria) REFERENCES Subcategorias (id_subcategoria)"
                + ");";
        
       
        try (Statement stmt = this.conexao.createStatement()) {
           
            stmt.execute(sqlMarcas);
            stmt.execute(sqlSubcategorias);
            stmt.execute(sqlRegistros);
            
            System.out.println("Tabelas verificadas/criadas com sucesso.");
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabelas: " + e.getMessage());
        }
    }
}