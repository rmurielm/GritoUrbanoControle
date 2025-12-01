import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RelatorioDAO {

    
    public List<String[]> gerarRelatorioDetalhado() {
        List<String[]> linhas = new ArrayList<>();
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();

        if (!conexaoSQLite.conectar()) return linhas;

        Connection conexao = conexaoSQLite.getConexao();

        String sql = "SELECT m.nome_marca, s.nome_subcategoria, "
                   + "SUM(r.quantidade) as total_qtd, "
                   + "SUM(r.valor_custo_total) as total_valor "
                   + "FROM RegistrosCompra r "
                   + "JOIN Marcas m ON r.id_marca = m.id_marca "
                   + "JOIN Subcategorias s ON r.id_subcategoria = s.id_subcategoria "
                   + "GROUP BY m.nome_marca, s.nome_subcategoria "
                   + "ORDER BY m.nome_marca ASC, s.nome_subcategoria ASC;";

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                linhas.add(new String[]{
                    rs.getString("nome_marca"),
                    rs.getString("nome_subcategoria"),
                    String.valueOf(rs.getInt("total_qtd")),
                    String.format("R$ %.2f", rs.getDouble("total_valor"))
                });
            }
        } catch (SQLException e) {
            System.err.println("Erro detalhado: " + e.getMessage());
        } finally {
            conexaoSQLite.desconectar();
        }
        return linhas;
    }

    
    public List<String[]> gerarRelatorioPorMarca() {
        List<String[]> linhas = new ArrayList<>();
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();

        if (!conexaoSQLite.conectar()) return linhas;

        Connection conexao = conexaoSQLite.getConexao();

        String sql = "SELECT m.nome_marca, "
                   + "SUM(r.quantidade) as total_qtd, "
                   + "SUM(r.valor_custo_total) as total_valor "
                   + "FROM RegistrosCompra r "
                   + "JOIN Marcas m ON r.id_marca = m.id_marca "
                   + "GROUP BY m.nome_marca "
                   + "ORDER BY total_valor DESC;"; 
        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                linhas.add(new String[]{
                    rs.getString("nome_marca"),
                    String.valueOf(rs.getInt("total_qtd")), 
                    String.format("R$ %.2f", rs.getDouble("total_valor"))
                });
            }
        } catch (SQLException e) {
            System.err.println("Erro resumo: " + e.getMessage());
        } finally {
            conexaoSQLite.desconectar();
        }
        return linhas;
    }
    
    public double getValorTotalGeral() {
        double total = 0.0;
        ConexaoSQLite conexaoSQLite = new ConexaoSQLite();

        if (!conexaoSQLite.conectar()) return 0.0;

        Connection conexao = conexaoSQLite.getConexao();

        String sql = "SELECT SUM(valor_custo_total) as total_geral FROM RegistrosCompra;";

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                total = rs.getDouble("total_geral");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao somar total geral: " + e.getMessage());
        } finally {
            conexaoSQLite.desconectar();
        }
        return total;
    }
}
