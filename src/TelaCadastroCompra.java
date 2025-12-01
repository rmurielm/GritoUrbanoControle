import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TelaCadastroCompra extends JFrame {

    
    private JTextField campoData;
    private JComboBox<Marca> comboMarcas;              
    private JComboBox<Subcategoria> comboSubcategorias; 
    private JTextField campoQuantidade;
    private JTextField campoValor;
    private JButton botaoSalvar;

    
    private MarcaDAO marcaDAO;
    private SubcategoriaDAO subcategoriaDAO;
    private CompraDAO compraDAO;

    public TelaCadastroCompra() {
        
        marcaDAO = new MarcaDAO();
        subcategoriaDAO = new SubcategoriaDAO();
        compraDAO = new CompraDAO();

        setTitle("Registrar Nova Compra - Grito Urbano");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        
        setLayout(new GridLayout(6, 1)); 

        
        
        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p1.add(new JLabel("Data (DD/MM/AAAA):"));
        campoData = new JTextField(10);
        
        
        LocalDate hoje = LocalDate.now();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        campoData.setText(hoje.format(formatador));
        
        p1.add(campoData);
        add(p1);

        
        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p2.add(new JLabel("Marca:"));
        comboMarcas = new JComboBox<>(); 
        carregarMarcasNoDropdown();      
        p2.add(comboMarcas);
        add(p2);

        
        JPanel p3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p3.add(new JLabel("Item:"));
        comboSubcategorias = new JComboBox<>();
        carregarSubcategoriasNoDropdown();
        p3.add(comboSubcategorias);
        add(p3);

        
        JPanel p4 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p4.add(new JLabel("Quantidade:"));
        campoQuantidade = new JTextField(5);
        p4.add(campoQuantidade);
        add(p4);

        
        JPanel p5 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p5.add(new JLabel("Valor Total (R$):"));
        campoValor = new JTextField(10);
        p5.add(campoValor);
        add(p5);

        
        JPanel p6 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        botaoSalvar = new JButton("FINALIZAR PEDIDO");
        botaoSalvar.setBackground(Color.GREEN); 
        p6.add(botaoSalvar);
        add(p6);

        
        botaoSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                salvarPedido();
            }
        });
    }

    
    private void carregarMarcasNoDropdown() {
        List<Marca> lista = marcaDAO.listarTodasCompleto();
        for (Marca m : lista) {
            comboMarcas.addItem(m); 
        }
    }

    
    private void carregarSubcategoriasNoDropdown() {
        List<Subcategoria> lista = subcategoriaDAO.listarTodasCompleto();
        for (Subcategoria s : lista) {
            comboSubcategorias.addItem(s);
        }
    }

    
    private void salvarPedido() {
        try {
            
            String data = campoData.getText();
            int qtd = Integer.parseInt(campoQuantidade.getText());
            
            double valor = Double.parseDouble(campoValor.getText().replace(",", "."));

            
            Marca marcaSelecionada = (Marca) comboMarcas.getSelectedItem();
            Subcategoria subSelecionada = (Subcategoria) comboSubcategorias.getSelectedItem();

            if (marcaSelecionada == null || subSelecionada == null) {
                JOptionPane.showMessageDialog(this, "Selecione a Marca e o Item!");
                return;
            }

           
            boolean sucesso = compraDAO.salvarCompra(
                data, 
                marcaSelecionada.getId(), 
                subSelecionada.getId(),   
                qtd, 
                valor
            );

            if (sucesso) {
                JOptionPane.showMessageDialog(this, "Pedido registrado com sucesso!");
                campoQuantidade.setText("");
                campoValor.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao gravar no banco.");
            }

        } catch (NumberFormatException erro) {
            JOptionPane.showMessageDialog(this, "Por favor, digite números válidos para Quantidade e Valor.");
        }
    }

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaCadastroCompra().setVisible(true));
    }
}