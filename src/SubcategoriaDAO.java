import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SubcategoriaDAO {

    public boolean salvar(String nomeSubcategoria) {
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();
        if (!conexaoSQLite.conectar()) return false;
        Connection conexao = conexaoSQLite.getConexao();
        
        String sql = "INSERT INTO Subcategorias (nome_subcategoria) VALUES (?);";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, nomeSubcategoria);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao salvar: " + e.getMessage());
            return false;
        } finally {
            conexaoSQLite.desconectar();
        }
    }

    
    public List<String> listar() {
        List<String> lista = new ArrayList<>();
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();
        if (!conexaoSQLite.conectar()) return lista;
        Connection conexao = conexaoSQLite.getConexao();

        String sql = "SELECT nome_subcategoria FROM Subcategorias ORDER BY nome_subcategoria;";
        try (Statement stmt = conexao.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(rs.getString("nome_subcategoria"));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar: " + e.getMessage());
        } finally {
            conexaoSQLite.desconectar();
        }
        return lista;
    }

    
    public List<Subcategoria> listarTodasCompleto() {
        List<Subcategoria> lista = new ArrayList<>();
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();
        
        if (!conexaoSQLite.conectar()) return lista;

        Connection conexao = conexaoSQLite.getConexao();
        String sql = "SELECT id_subcategoria, nome_subcategoria FROM Subcategorias ORDER BY nome_subcategoria;";

        try (Statement stmt = conexao.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                
                int id = rs.getInt("id_subcategoria");
                String nome = rs.getString("nome_subcategoria");
                lista.add(new Subcategoria(id, nome));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar subcategorias completas: " + e.getMessage());
        } finally {
            conexaoSQLite.desconectar();
        }
        return lista;
    }
}