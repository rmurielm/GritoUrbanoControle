import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("Sistema de Compras - Grito Urbano Skateshop");
        setSize(600, 450); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        

        setLayout(new GridLayout(3, 2, 10, 10));


        JButton btnCompra = criarBotao("Registrar Nova Compra", Color.decode("#d1e7dd"));
        btnCompra.addActionListener(e -> new TelaCadastroCompra().setVisible(true));
        add(btnCompra);


        JButton btnRelatorios = criarBotao("Ver Relatórios (Somas)", Color.decode("#cfe2ff"));
        btnRelatorios.addActionListener(e -> new TelaRelatorios().setVisible(true));
        add(btnRelatorios);


        JButton btnHistorico = criarBotao("Histórico / Excluir", Color.decode("#ffe69c"));
        btnHistorico.addActionListener(e -> new TelaHistorico().setVisible(true));
        add(btnHistorico);


        add(new JLabel("")); 


        JButton btnMarcas = criarBotao("Gerenciar Marcas", Color.decode("#f8d7da"));
        btnMarcas.addActionListener(e -> new TelaMarcas().setVisible(true));
        add(btnMarcas);

        
        JButton btnItens = criarBotao("Gerenciar Itens", Color.decode("#fff3cd"));
        btnItens.addActionListener(e -> new TelaSubcategorias().setVisible(true));
        add(btnItens);
        
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }

    private JButton criarBotao(String texto, Color corFundo) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(corFundo);
        btn.setFocusPainted(false);
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }
}