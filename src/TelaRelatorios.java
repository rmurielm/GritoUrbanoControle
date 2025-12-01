import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaRelatorios extends JFrame {

    private JTabbedPane abas;
    private RelatorioDAO relatorioDAO;

    
    private JTable tabelaDetalhada;
    private DefaultTableModel modeloDetalhado;

    
    private JTable tabelaMarca;
    private DefaultTableModel modeloMarca;
    
    
    private JLabel lblValorTotal;

    public TelaRelatorios() {
        relatorioDAO = new RelatorioDAO();

        setTitle("Relatórios Gerenciais - Grito Urbano");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        
        abas = new JTabbedPane();

        
        modeloDetalhado = new DefaultTableModel(new String[]{"Marca", "Item", "Qtd", "Valor Total"}, 0);
        tabelaDetalhada = new JTable(modeloDetalhado);
        JScrollPane scroll1 = new JScrollPane(tabelaDetalhada);
        abas.addTab("Detalhado (Item a Item)", scroll1);

        
        modeloMarca = new DefaultTableModel(new String[]{"Marca", "Total Peças", "Valor Gasto Total"}, 0);
        tabelaMarca = new JTable(modeloMarca);
        JScrollPane scroll2 = new JScrollPane(tabelaMarca);
        abas.addTab("Resumo Financeiro por Marca", scroll2);

        add(abas, BorderLayout.CENTER);

        
        JPanel painelSul = new JPanel(new BorderLayout());
        painelSul.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); 

        
        JButton btnAtualizar = new JButton("Atualizar Dados");
        btnAtualizar.addActionListener(e -> carregarDados());
        painelSul.add(btnAtualizar, BorderLayout.WEST);

        
        lblValorTotal = new JLabel("TOTAL GERAL: R$ 0,00");
        lblValorTotal.setFont(new Font("Arial", Font.BOLD, 20)); 
        lblValorTotal.setForeground(Color.BLUE); 
        painelSul.add(lblValorTotal, BorderLayout.EAST);

        add(painelSul, BorderLayout.SOUTH);

        
        carregarDados();
    }

    private void carregarDados() {
        
        modeloDetalhado.setRowCount(0);
        List<String[]> dadosDet = relatorioDAO.gerarRelatorioDetalhado();
        for (String[] l : dadosDet) modeloDetalhado.addRow(l);

        
        modeloMarca.setRowCount(0);
        List<String[]> dadosMarca = relatorioDAO.gerarRelatorioPorMarca();
        for (String[] l : dadosMarca) modeloMarca.addRow(l);
        
        
        double totalGeral = relatorioDAO.getValorTotalGeral();
        lblValorTotal.setText(String.format("TOTAL GERAL GASTO: R$ %.2f", totalGeral));
    }
}