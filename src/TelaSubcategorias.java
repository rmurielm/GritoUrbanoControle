import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;


public class TelaSubcategorias extends JFrame {

    
    private JTextField campoNomeSubcategoria;
    private JButton botaoSalvar;
    private JTextArea areaListaSubcategorias;
    private JButton botaoAtualizar;

    
    private SubcategoriaDAO subcategoriaDAO;

    
    public TelaSubcategorias() {
        
        this.subcategoriaDAO = new SubcategoriaDAO();

        
        setTitle("Cadastro de Subcategorias - Grito Urbano");
        setSize(400, 300); 
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        
        
JPanel painelNorte = new JPanel(new GridLayout(2, 1)); 


JPanel painelLinha1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
painelLinha1.add(new JLabel("Nome da Subcategoria:"));
campoNomeSubcategoria = new JTextField(20);
painelLinha1.add(campoNomeSubcategoria);


JPanel painelLinha2 = new JPanel(new FlowLayout(FlowLayout.LEFT)); 
botaoSalvar = new JButton("Salvar");
painelLinha2.add(botaoSalvar);


painelNorte.add(painelLinha1);
painelNorte.add(painelLinha2);


add(painelNorte, BorderLayout.NORTH);

        
        areaListaSubcategorias = new JTextArea();
        areaListaSubcategorias.setEditable(false);
        
        JScrollPane scrollPane = new JScrollPane(areaListaSubcategorias);
        add(scrollPane, BorderLayout.CENTER);

        
        JPanel painelSul = new JPanel(new FlowLayout(FlowLayout.CENTER));
        botaoAtualizar = new JButton("Atualizar Lista");
        painelSul.add(botaoAtualizar);
        
        add(painelSul, BorderLayout.SOUTH);

        
        configurarAcoesBotoes();

        
        atualizarListaSubcategorias();
    }

    
    private void configurarAcoesBotoes() {
        
        
        botaoSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nomeSubcategoria = campoNomeSubcategoria.getText().trim();

                if (nomeSubcategoria.isEmpty()) {
                    JOptionPane.showMessageDialog(TelaSubcategorias.this, 
                        "Por favor, digite o nome da subcategoria.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean salvou = subcategoriaDAO.salvar(nomeSubcategoria);

                if (salvou) {
                    JOptionPane.showMessageDialog(TelaSubcategorias.this, 
                        "Subcategoria salva com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    
                    campoNomeSubcategoria.setText("");
                    atualizarListaSubcategorias();
                } else {
                    JOptionPane.showMessageDialog(TelaSubcategorias.this, 
                        "Erro ao salvar. A subcategoria já existe ou houve um problema no banco.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        
        botaoAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizarListaSubcategorias();
            }
        });
    }

    
    private void atualizarListaSubcategorias() {
        List<String> subcategorias = subcategoriaDAO.listar();

        areaListaSubcategorias.setText("");

        if (subcategorias.isEmpty()) {
            areaListaSubcategorias.setText("-- Nenhuma subcategoria cadastrada --");
        } else {
            for (String subcategoria : subcategorias) {
                areaListaSubcategorias.append(subcategoria + "\n");
            }
        }
    }

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                
                new TelaSubcategorias().setVisible(true);
            }
        });
    }
}