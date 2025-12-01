import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;


public class TelaMarcas extends JFrame {

   
    private JTextField campoNomeMarca;
    private JButton botaoSalvar;
    private JTextArea areaListaMarcas;
    private JButton botaoAtualizar;

    
    private MarcaDAO marcaDAO;

    
    public TelaMarcas() {
        
        this.marcaDAO = new MarcaDAO();

        
        setTitle("Cadastro de Marcas - Grito Urbano");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        
        
JPanel painelNorte = new JPanel(new GridLayout(2, 1)); 


JPanel painelLinha1 = new JPanel(new FlowLayout(FlowLayout.LEFT)); 
painelLinha1.add(new JLabel("Nome da Marca:")); 
campoNomeMarca = new JTextField(20);
painelLinha1.add(campoNomeMarca);


JPanel painelLinha2 = new JPanel(new FlowLayout(FlowLayout.LEFT)); 
botaoSalvar = new JButton("Salvar");
painelLinha2.add(botaoSalvar);


painelNorte.add(painelLinha1);
painelNorte.add(painelLinha2);


add(painelNorte, BorderLayout.NORTH);

        
        areaListaMarcas = new JTextArea();
        areaListaMarcas.setEditable(false);
        
        
        JScrollPane scrollPane = new JScrollPane(areaListaMarcas);
        
        
        add(scrollPane, BorderLayout.CENTER);

        
        JPanel painelSul = new JPanel(new FlowLayout(FlowLayout.CENTER));
        botaoAtualizar = new JButton("Atualizar Lista");
        painelSul.add(botaoAtualizar);

        
        add(painelSul, BorderLayout.SOUTH);

        
        configurarAcoesBotoes();

        
        atualizarListaMarcas();
    }

    
    private void configurarAcoesBotoes() {
        
        
        botaoSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String nomeMarca = campoNomeMarca.getText().trim(); 
                
                if (nomeMarca.isEmpty()) {
                    JOptionPane.showMessageDialog(TelaMarcas.this, 
                        "Por favor, digite o nome da marca.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return; 
                }

                
                boolean salvou = marcaDAO.salvar(nomeMarca);

                if (salvou) {
                    JOptionPane.showMessageDialog(TelaMarcas.this, 
                        "Marca salva com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    
                    campoNomeMarca.setText(""); 
                    atualizarListaMarcas(); 
                } else {
                    JOptionPane.showMessageDialog(TelaMarcas.this, 
                        "Erro ao salvar. A marca já existe ou houve um problema no banco.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        
        botaoAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizarListaMarcas();
            }
        });
    }

    
    private void atualizarListaMarcas() {
        
        List<String> marcas = marcaDAO.listar();

        
        areaListaMarcas.setText("");

        
        if (marcas.isEmpty()) {
            areaListaMarcas.setText("-- Nenhuma marca cadastrada --");
        } else {
            for (String marca : marcas) {
                areaListaMarcas.append(marca + "\n"); 
            }
        }
    }

    
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                
                new TelaMarcas().setVisible(true);
            }
        });
    }
}