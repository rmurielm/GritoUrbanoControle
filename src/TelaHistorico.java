import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class TelaHistorico extends JFrame {

    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JButton botaoExcluir;
    private CompraDAO compraDAO;

    public TelaHistorico() {
        compraDAO = new CompraDAO();

        setTitle("Histórico de Compras - Grito Urbano");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Histórico Completo (Selecione uma linha para excluir)", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(titulo, BorderLayout.NORTH);



        String[] colunas = {"ID", "Data", "Marca", "Item", "Qtd", "Valor"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabela = new JTable(modeloTabela);
        JScrollPane scrollPane = new JScrollPane(tabela);
        add(scrollPane, BorderLayout.CENTER);


        JPanel painelSul = new JPanel();
        
        botaoExcluir = new JButton("Excluir Compra Selecionada");
        botaoExcluir.setBackground(Color.RED);
        botaoExcluir.setForeground(Color.WHITE);
        painelSul.add(botaoExcluir);

        add(painelSul, BorderLayout.SOUTH);


        botaoExcluir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                excluirItemSelecionado();
            }
        });


        carregarDados();
    }

    private void carregarDados() {
        modeloTabela.setRowCount(0);
        List<String[]> lista = compraDAO.listarTodasCompras();
        for (String[] linha : lista) {
            modeloTabela.addRow(linha);
        }
    }

    private void excluirItemSelecionado() {

        int linhaSelecionada = tabela.getSelectedRow();

        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma compra na tabela para excluir.");
            return;
        }


        String idString = (String) tabela.getValueAt(linhaSelecionada, 0);
        int idParaExcluir = Integer.parseInt(idString);
        

        String marca = (String) tabela.getValueAt(linhaSelecionada, 2);
        String valor = (String) tabela.getValueAt(linhaSelecionada, 5);


        int confirmacao = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja apagar a compra da " + marca + " de " + valor + "?",
            "Excluir Compra", JOptionPane.YES_NO_OPTION);

        if (confirmacao == JOptionPane.YES_OPTION) {
        
            boolean sucesso = compraDAO.excluirCompra(idParaExcluir);
            if (sucesso) {
                JOptionPane.showMessageDialog(this, "Compra excluída!");
                carregarDados();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao excluir.");
            }
        }
    }
    
}