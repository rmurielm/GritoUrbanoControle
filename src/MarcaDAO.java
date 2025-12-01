import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MarcaDAO {

    
    public boolean salvar(String nomeMarca) {
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();
        if (!conexaoSQLite.conectar()) return false;
        Connection conexao = conexaoSQLite.getConexao();
        
        String sql = "INSERT INTO Marcas (nome_marca) VALUES (?);";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, nomeMarca);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao salvar marca: " + e.getMessage());
            return false;
        } finally {
            conexaoSQLite.desconectar();
        }
    }

    
    public List<String> listar() {
        List<String> listaMarcas = new ArrayList<>();
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();
        if (!conexaoSQLite.conectar()) return listaMarcas;
        Connection conexao = conexaoSQLite.getConexao();

        String sql = "SELECT nome_marca FROM Marcas ORDER BY nome_marca;";
        try (Statement stmt = conexao.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                listaMarcas.add(rs.getString("nome_marca"));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar marcas: " + e.getMessage());
        } finally {
            conexaoSQLite.desconectar();
        }
        return listaMarcas;
    }

    
    public List<Marca> listarTodasCompleto() {
        List<Marca> lista = new ArrayList<>();
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();
        
        if (!conexaoSQLite.conectar()) return lista;

        Connection conexao = conexaoSQLite.getConexao();
        String sql = "SELECT id_marca, nome_marca FROM Marcas ORDER BY nome_marca;";

        try (Statement stmt = conexao.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                
                int id = rs.getInt("id_marca");
                String nome = rs.getString("nome_marca");
                lista.add(new Marca(id, nome));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar marcas completas: " + e.getMessage());
        } finally {
            conexaoSQLite.desconectar();
        }
        return lista;
    }
}