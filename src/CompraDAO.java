import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CompraDAO {

   
    public boolean salvarCompra(String data, int idMarca, int idSubcategoria, int quantidade, double valorTotal) {
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();
        
        if (!conexaoSQLite.conectar()) {
            return false;
        }

        Connection conexao = conexaoSQLite.getConexao();
        
        
        String sql = "INSERT INTO RegistrosCompra "
                   + "(data_compra, id_marca, id_subcategoria, quantidade, valor_custo_total) "
                   + "VALUES (?, ?, ?, ?, ?);";
        
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            
            stmt.setString(1, data);            
            stmt.setInt(2, idMarca);            
            stmt.setInt(3, idSubcategoria);     
            stmt.setInt(4, quantidade);        
            stmt.setDouble(5, valorTotal);      
            
            stmt.executeUpdate();
            System.out.println("Compra registrada com sucesso!");
            return true;
            
        } catch (SQLException e) {
            System.err.println("Erro ao registrar compra: " + e.getMessage());
            return false;
        } finally {
            conexaoSQLite.desconectar();
        }
    }
    
    public java.util.List<String[]> listarTodasCompras() {
        java.util.List<String[]> lista = new java.util.ArrayList<>();
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();

        if (!conexaoSQLite.conectar()) return lista;

        Connection conexao = conexaoSQLite.getConexao();

        String sql = "SELECT r.id_registro, r.data_compra, m.nome_marca, s.nome_subcategoria, r.quantidade, r.valor_custo_total "
                   + "FROM RegistrosCompra r "
                   + "JOIN Marcas m ON r.id_marca = m.id_marca "
                   + "JOIN Subcategorias s ON r.id_subcategoria = s.id_subcategoria "
                   + "ORDER BY r.id_registro DESC;"; 

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             java.sql.ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new String[]{
                    String.valueOf(rs.getInt("id_registro")), 
                    rs.getString("data_compra"),
                    rs.getString("nome_marca"),
                    rs.getString("nome_subcategoria"),
                    String.valueOf(rs.getInt("quantidade")),
                    String.format("R$ %.2f", rs.getDouble("valor_custo_total"))
                });
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar histórico: " + e.getMessage());
        } finally {
            conexaoSQLite.desconectar();
        }
        return lista;
    }

    
    public boolean excluirCompra(int idRegistro) {
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();
        if (!conexaoSQLite.conectar()) return false;
        Connection conexao = conexaoSQLite.getConexao();

        String sql = "DELETE FROM RegistrosCompra WHERE id_registro = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idRegistro);
            int afetados = stmt.executeUpdate();
            return afetados > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir compra: " + e.getMessage());
            return false;
        } finally {
            conexaoSQLite.desconectar();
        }
    }
}

